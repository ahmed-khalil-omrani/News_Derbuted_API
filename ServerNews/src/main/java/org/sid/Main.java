package org.sid;

import jakarta.websocket.WebSocketContainer;
import org.glassfish.tyrus.server.Server;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Server server=new Server("localhost",8080,"/ws",null,NewsEndpoint.class);
        try{
            server.start();
            System.out.println("the server run on ws://localhost:8080/ws/news");
            synchronized (NewsEndpoint.class){
                NewsEndpoint.class.wait();

            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
server.stop();
System.out.println("the server end");
        }
    }
}