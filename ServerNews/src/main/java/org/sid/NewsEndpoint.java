package org.sid;


import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import jakarta.websocket.OnClose;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;


import java.io.IOException;
import java.nio.channels.ScatteringByteChannel;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@ServerEndpoint("/news")
public class NewsEndpoint {
    private static final Map<Session,NewsApiClient> sessions=new ConcurrentHashMap<>();
    private Gson gson=new Gson();
    @OnOpen
    public void onOpen(Session s) {
        NewsApiClient apiClient=new NewsApiClient();
        sessions.put(s, apiClient);
        System.out.println("a client with id=" + s.getId() + " is connected");
        apiClient.ApiClient(s);
    }
    @OnMessage
   public void onMessage(String message,Session session){
        NewsApiClient apiClient=sessions.get(session);
        JsonObject messageOnJson=gson.fromJson(message,JsonObject.class);
        String action=messageOnJson.get("action").getAsString();

        if (apiClient != null ) {
            if(action.equals("changeLanguage")){
                String language=messageOnJson.get("language").getAsString();
            apiClient.getNewsByLanguage(language, session);}
            else if(action.equals("search")){
                String language=messageOnJson.get("language").getAsString();
                String query=messageOnJson.get("query").getAsString();
                apiClient.getNewsBySearch(language,query,session);
            }
        } else {
            System.err.println("No NewsApiClient found for session: " + session.getId());
        }

    }
    @OnClose
    public  void onClose(Session s){
        for (Session se : sessions.keySet()) {
            if (se.getId().equals(s.getId())) {
                sessions.remove(se);
                break;
            }
        }
    }




}
