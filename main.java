class MyThread implements Runnable {
    public void run() {
        System.out.println("Thread is running");
    }
}

class main {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            Thread t = new Thread(new MyThread());
            t.start();
            System.out.println("Thread " + i + " created successfully");
        }
    }
}