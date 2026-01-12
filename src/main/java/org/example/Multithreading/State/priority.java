package org.example.Multithreading.State;

public class priority extends Thread{
    public priority(String name) {
        super(name);
    }

    @Override
    public void run() {
      for (int i=0;i<=5 ;i++) {
          System.out.println(Thread.currentThread().getName() + "  -Priority:-" + Thread.currentThread().getPriority()+"  -count:-"+i);
//          Thread.yield(); ---->>>> ye hint deta h schedular ko ki dusre thread bhi print krao
          try {
              Thread.sleep(5000);
          } catch (InterruptedException e) {
              System.out.println("INTERRUPTED ERROR :-"+e);
          }
      }
    }

    public static void main(String[] args) {
        priority l = new priority("Low priority");
        priority m = new priority("medium priority");
        priority h = new priority("high priority");
        l.setPriority(Thread.MIN_PRIORITY);
        m.setPriority(Thread.NORM_PRIORITY);
        h.setPriority(Thread.MAX_PRIORITY);
        l.start();
        m.start();
        h.start();
//      isme ye nhi hoga ki HIGH PRIORITY  h toh phle
//      HIGH run -->MEDIUM run ->> LOW run  ----->>>> this is executable for single core processor
//      But in case of multiple core processor ,it is totally depended on our JVM ,bcz --->> PARALLEL EXECUTION OCCURRED
        System.out.println(l.getState());

//        🔹 interrupt() ka Effect
//        Agar thread SLEEPING / WAITING state me hai → turant InterruptedException aata hai aur wo state chhod deta hai.
//        Agar thread RUNNABLE state me hai → koi exception turant nahi aata. Sirf interrupt flag true ho jata hai.
//        Next time jab wo sleep() ya wait() jaise blocking call karega, tab exception throw hoga.

//        l.interrupt();

//

    }
}
