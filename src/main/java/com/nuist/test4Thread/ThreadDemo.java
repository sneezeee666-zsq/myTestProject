package com.nuist.test4Thread;

public class ThreadDemo {
    // 方式2：实现Runnable接口
    static class MyRunnable implements Runnable {
        @Override
        public void run() {
            System.out.println("线程2运行中: " + Thread.currentThread().getName());
        }
    }

    public static void main(String[] args) {
        // 启动方式2
        Thread t2 = new Thread(new MyRunnable());
        t2.start();

        // Lambda表达式简化写法（Java 8+）
        Thread t2_lambda = new Thread(() ->
                System.out.println("线程2-Lambda运行中: " + Thread.currentThread().getName())
        );
        t2_lambda.start();
    }
}
//特点：

//避免了单继承的限制，推荐使用。

//更适合多个线程共享同一任务代码（同一个Runnable实例传给多个Thread）。

//将任务（业务逻辑）与线程的创建/运行分离。