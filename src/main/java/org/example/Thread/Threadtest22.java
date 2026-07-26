package org.example.Thread;

public class Threadtest22 extends Thread {
    public static void main(String[] args) {
        Threadtest22 t1=new Threadtest22();
        Thread t=new Thread(t1);
        //t.run();
        try {

            t.start();
            t.start();
        }catch (Exception e){
            e.printStackTrace();
        }
        System.out.println(t.getName());

    }
}
