class MyDaemonThread extends Thread {
public void run() {
try {
while (true) {
System.out.println(Thread.currentThread().getName() + " : DaemonThread running...");
Thread.sleep(1000);
}
} catch(InterruptedException e) {
System.out.println(e);
} finally {
System.out.println("DaemonThread exiting...");
}
}
}
class MyuserThread extends Thread {
public void run() {
try {
for(int i=1;i<=5;i++) {
System.out.println(Thread.currentThread().getName() +": userThread running" +i);
Thread.sleep(500);
}
} catch(InterruptedException e) {
System.out.println(e);
}
}
}
public class DaemonThreadExample {
public static void main(String[] args) {
MyDaemonThread daemonThread = new MyDaemonThread();
MyuserThread userThread = new MyuserThread();
daemonThread.setDaemon(true);
daemonThread.setName("DaemonThread");
userThread.setName("User Thread");
daemonThread.start();
userThread.start();
try {
userThread.join();
} catch (InterruptedException e) {
System.out.println(e);
}
System.out.println("Main thread finished, program will exit once user threads are done");
}
}