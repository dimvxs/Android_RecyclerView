package com.example.recyclerview;

public class Gift {
    private String name;
    private int price;
    private int imageResId;
    private boolean isSelected;

    public Gift(String name, int price, int imageResId) {
        this.name = name;
        this.price = price;
        this.imageResId = imageResId;
        this.isSelected = false;
    }

    public String getName() { return name; }
    public int getPrice() { return price; }
    public int getImageResId() { return imageResId; }
    public boolean isSelected() { return isSelected; }
    public void setSelected(boolean selected) { isSelected = selected; }
}
