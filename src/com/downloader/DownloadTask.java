package com.downloader;

import java.util.concurrent.Callable;

public class DownloadTask implements Callable<String> {

    private String url;
    private String destination;

    public DownloadTask(String url, String destination) {
        this.url = url;
        this.destination = destination;
    }



    @Override
    public String call() throws InterruptedException{
        System.out.println("Downloading " + url);
        try{
            Thread.sleep(5000);
        }
        catch(InterruptedException e){
            Thread.currentThread().interrupt();
            return "Download interrupted for " + url;
        }
        System.out.println("Download completed for " + url);

        return " Download successful for " + url;
    }
}
