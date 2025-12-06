package com.downloader;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class DownloadManager {

    private static final int NUM_THREADS = 4;
    private ExecutorService executor;


    public DownloadManager() {
        executor = Executors.newFixedThreadPool(NUM_THREADS);

    }

    public void startDownload(String[] url, String destination) {

        List<Callable<String>> tasks = new ArrayList<>();
        for(String s : url) {
            if (DownloadUtils.isValidURL(s)) {
                tasks.add(new DownloadTask(s, destination));
            }
            else{
                System.out.println("Invalid URL: " + s);
            }
        }

        try {
            List<Future<String>> results = executor.invokeAll(tasks);
            for (Future<String> result : results) {
                try{
                    System.out.println(result.get());
                }catch(ExecutionException | InterruptedException e){
                    e.printStackTrace();
                }

            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            executor.shutdown();
        }

    }

    public static void main(String[] args) {
        String[] urls = {
                "https://www.baidu.com/file1.zip",
                "https://www.baidu.com/file2.zip",
                "https://www.baidu.com/file3.zip",
                "https://www.baidu.com/file4.zip",
        };

        String destination = "/path/to/destination";

        DownloadManager dm = new DownloadManager();
        dm.startDownload(urls, destination);

    }
}
