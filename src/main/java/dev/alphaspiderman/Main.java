package dev.alphaspiderman;

import nu.pattern.OpenCV;

public class Main {

    static {
        OpenCV.loadLocally();
    }

    public static void main(String[] args) {
        MainGUI.main(args);
    }
}
