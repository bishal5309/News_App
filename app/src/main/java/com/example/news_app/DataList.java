package com.example.news_app;

public class DataList {

    String img_link, titel, dec;

    public DataList(String img_link, String titel, String dec) {
        this.img_link = img_link;
        this.titel = titel;
        this.dec = dec;
    }

    public String getImgLink() {
        return img_link;
    }

    public String getTitel() {
        return titel;
    }

    public String getDec() {
        return dec;
    }
}