package com.example.tuananh_bt; // Thay bằng package của bạn

public class MyModel {
    private String text;
    private int imageResId; // Resource ID của ảnh

    public MyModel(String text, int imageResId) {
        this.text = text;
        this.imageResId = imageResId;
    }

    public String getText() {
        return text;
    }

    public int getImageResId() {
        return imageResId;
    }
}