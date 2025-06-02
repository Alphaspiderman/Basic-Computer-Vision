package dev.alphaspiderman;

import org.opencv.core.Core;

import nu.pattern.OpenCV;

public class Main {

    static {
        OpenCV.loadLocally();
    }

    public static void main(String[] args) {
        System.out.println("Welcome to OpenCV Version: " + Core.VERSION);
    }
}