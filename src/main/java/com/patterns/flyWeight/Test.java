package com.patterns.flyWeight;

public class Test {

    public static void main(String[] args) {

        Forest forest = new Forest();

        forest.addTree("Oak", "OakTexture", "Green", 10, 20);
        forest.addTree("Oak", "OakTexture", "Green", 30, 40);
        forest.addTree("Pine", "PineTexture", "DarkGreen", 50, 60);

        forest.renderForest();
    }
}