package org.sid;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import jakarta.websocket.Session;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.*;

public class NewsApiClient{


    private String url="https://newsapi.org/v2/top-headlines?";
    private static final String apiKey="0b82aa8b43c5499a935c83885fda9d81";
    private OkHttpClient client=new OkHttpClient();
    private   Gson gson=new Gson();
    private final static Object lock=new Object();
    private ScheduledExecutorService scheduler;


    private Callable<JsonArray> buildSchedular(String Api_url){
        Callable<JsonArray> task = () -> {
            Request request = new Request.Builder().url(Api_url).build();
            try (Response response = client.newCall(request).execute()) {
                if (!response.isSuccessful()) {
                    throw new IOException("Unexpected Http code: " + response);
                }
                String responseBody = response.body().string();
                JsonObject jsonObject = gson.fromJson(responseBody, JsonObject.class);
                if (jsonObject.has("articles")) {
                    return jsonObject.getAsJsonArray("articles");
                } else {
                    return gson.fromJson(responseBody, JsonArray.class);
                }
            }

    };
        return task;}
    public void ApiClient(Session s){
       String Api_url=url+"language=en&pageSize=25&apiKey="+apiKey;
        if (scheduler != null && !scheduler.isShutdown()) {
            scheduler.shutdownNow();
            System.out.println("this client ="+s.getId()+" the privouse schedular is shut down");
        }

        System.out.println(Api_url);
        scheduler = Executors.newScheduledThreadPool(1);
        Callable<JsonArray> task;
        synchronized (lock){
            task=buildSchedular(Api_url);
        };
        scheduler.scheduleAtFixedRate(()->{
            try{
                JsonArray articales=task.call();
                s.getBasicRemote().sendObject(articales);
                System.out.println(Api_url+"for user id= "+s.getId());

            }catch (Exception e){e.printStackTrace();}
        },0,5,TimeUnit.HOURS);

    }

    public void getNewsByLanguage(String language,Session s){

        System.out.println(language);
        String Api_url=url+"language="+language+"&pageSize=25&apiKey="+apiKey;
        if (scheduler != null && !scheduler.isShutdown()) {
            scheduler.shutdownNow();
            System.out.println("this client ="+s.getId()+" the privouse schedular is shut down");
        }
        scheduler = Executors.newScheduledThreadPool(1);
        Callable<JsonArray> task;
        synchronized (lock){
            task=buildSchedular(Api_url);
        };
        scheduler.scheduleAtFixedRate(()->{
            try{
                System.out.println(Api_url+"for user id= "+s.getId());
                JsonArray articales=task.call();
                s.getBasicRemote().sendObject(articales);


            }catch (Exception e){e.printStackTrace();}
        },0,5,TimeUnit.HOURS);
    }
    public void getNewsBySearch(String language,String query,Session s){
        String Api_url="https://newsapi.org/v2/everything?q="+query+"&from="+ LocalDate.now().minusMonths(1) +"&to="+LocalDate.now()+"&sortBy=popularity&language="+language+"&apiKey="+apiKey;
        System.out.println(language);

        if (scheduler != null && !scheduler.isShutdown()) {
            scheduler.shutdownNow();
            System.out.println("this client ="+s.getId()+" the privouse schedular is shut down");
        }
        scheduler = Executors.newScheduledThreadPool(1);
        Callable<JsonArray> task;
        synchronized (lock){
            task=buildSchedular(Api_url);
        };
        scheduler.scheduleAtFixedRate(()->{
            try{
                System.out.println(Api_url+"for user id= "+s.getId());
                JsonArray articales=task.call();
                s.getBasicRemote().sendObject(articales);


            }catch (Exception e){e.printStackTrace();}
        },0,2,TimeUnit.HOURS);
    }
}
