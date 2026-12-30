package com.example.finalproject_test;

public abstract class BaseController {

    protected VTSClient vtsClient;

    public void setVtsClient(VTSClient client) {
        this.vtsClient = client;
        onVTSClientSet();
    }
    public VTSClient getVtsClient() {
        return vtsClient;
    }

    protected void onVTSClientSet() {
    }
}