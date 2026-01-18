package org.sid;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import jakarta.websocket.*;

import java.net.URI;
import java.util.Scanner;

@ClientEndpoint(decoders = {JsonArrayDecoder.class})

public class Main {
    private Session session;

    @OnOpen
    public void onOpen(Session session) {
        System.out.println("Connected to the server.");
        this.session = session;
    }

    @OnMessage
    public void onMessage(JsonArray news)
    {
        news.forEach(item -> {
            JsonObject article = item.getAsJsonObject();
            System.out.println("Title: " + article.get("title").getAsString());
            System.out.println("Published At: " + article.get("publishedAt").getAsString());
            System.out.println("URL: " + article.get("url").getAsString());
            System.out.println("-----");
        });
    }

    @OnClose
    public void onClose(Session session)
    {
        System.out.println("Disconnected from the server.");
    }

    public void sendMessage(String message) {
        if (session != null && session.isOpen()) {
            try {
                session.getBasicRemote().sendText(message);
            } catch (Exception e) {
                System.err.println("Error sending message: " + e.getMessage());
            }
        } else {
            System.out.println("Cannot send message. Session is closed.");
        }
    }

    public static void main(String[] args) {
        try {
            Scanner sc=new Scanner(System.in);
            WebSocketContainer container = ContainerProvider.getWebSocketContainer();
            Main client = new Main();
            //client instance is the one to be connected to the server
            System.out.println("givr me the task");
            String q=sc.nextLine();
                System.out.println("give me the language");
                String l=sc.nextLine();
            container.connectToServer(client, new URI("ws://localhost:8080/ws/news?q="+q+"&language="+l));

            System.out.println("Chat client started. Type your messages:");

            // Simple infinite loop for sending messages
            Scanner scanner = new Scanner(System.in);
            while (true) {
                String message = scanner.nextLine();
                client.sendMessage(message);
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}