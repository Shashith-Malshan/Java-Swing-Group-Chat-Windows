/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ooptask;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/**
 *
 * @author Shashith
 */
public class ChatObservable {
    
    
    
    
    
    private ArrayList<ChatObserver> observerList=new ArrayList<>();
    
    public void addObserver(ChatObserver chatObserver){
        observerList.add(chatObserver);
    }
    
    public void sendMessage(String observerNm,String message){
        LocalDateTime dateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedDateTime=dateTime.format(formatter);
    
        for(ChatObserver chatObserver:observerList){
            if(observerNm.equalsIgnoreCase(chatObserver.toString())){
                chatObserver.setMessage("Me"+":"+message+"\n"+formattedDateTime+"\n");
            }else{
                chatObserver.setMessage(observerNm+":"+message+"\n"+formattedDateTime+"\n");
            }
        }
    }
    
    
    
}
