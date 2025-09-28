/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ooptask;

/**
 *
 * @author Shashith
 */
public class Demo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       ChatObservable chatObservable=new ChatObservable();
       AddSenderForm addSenderForm=new AddSenderForm(chatObservable);
       
       chatObservable.addObserver(new KamalObCo(chatObservable,addSenderForm));
       chatObservable.addObserver(new SamanObCo(chatObservable,addSenderForm));
       chatObservable.addObserver(new WimalObCo(chatObservable,addSenderForm));
       //chatObservable.addObserver(new NewObCo(chatObservable,addSenderForm));
   
    
    
    }
    
}
