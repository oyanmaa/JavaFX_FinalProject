package com.example.finalproject;

public abstract class BaseController {

    protected VTSClient vtsClient;

    public void setVtsClient(VTSClient client) {
        this.vtsClient = client;
        onVTSClientSet();
    }

    protected void onVTSClientSet() {
    }
}