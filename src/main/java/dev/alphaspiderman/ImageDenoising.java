package dev.alphaspiderman;

import org.opencv.core.Mat;
import org.opencv.highgui.HighGui;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

public class ImageDenoising {
    public void applyMeanFilter(String imagePath) {
        System.out.println("Applying Mean Filter on image: " + imagePath);
        Mat loadedImage = Imgcodecs.imread(imagePath);
        if (loadedImage.empty()) {
            System.out.println("Error: Could not load image at " + imagePath);
            return;
        }

        Mat grayImage = new Mat();
        Imgproc.cvtColor(loadedImage, grayImage, Imgproc.COLOR_BGR2GRAY);

        Mat denoisedImage = new Mat();
        Imgproc.GaussianBlur(grayImage, denoisedImage, new org.opencv.core.Size(3, 3), 0);
        HighGui.imshow("Mean Filtered Image", denoisedImage);
        HighGui.waitKey(0);
    }

    public void applyMedianFilter(String imagePath) {
        System.out.println("Applying Median Filter on image: " + imagePath);
        Mat loadedImage = Imgcodecs.imread(imagePath);
        if (loadedImage.empty()) {
            System.out.println("Error: Could not load image at " + imagePath);
            return;
        }

        Mat grayImage = new Mat();
        Imgproc.cvtColor(loadedImage, grayImage, Imgproc.COLOR_BGR2GRAY);

        Mat denoisedImage = new Mat();
        Imgproc.medianBlur(grayImage, denoisedImage, 5);
        HighGui.imshow("Median Filtered Image", denoisedImage);
        HighGui.waitKey(0);
    }

    public void applyLaplacianFilter(String imagePath) {
        System.out.println("Applying Laplacian Filter on image: " + imagePath);
        Mat loadedImage = Imgcodecs.imread(imagePath);
        if (loadedImage.empty()) {
            System.out.println("Error: Could not load image at " + imagePath);
            return;
        }

        Mat grayImage = new Mat();
        Imgproc.cvtColor(loadedImage, grayImage, Imgproc.COLOR_BGR2GRAY);

        Mat laplacianImage = new Mat();
        Imgproc.Laplacian(grayImage, laplacianImage, grayImage.depth());
        Mat denoisedImage = new Mat();
        Imgproc.GaussianBlur(laplacianImage, denoisedImage, new org.opencv.core.Size(3, 3), 0);

        HighGui.imshow("Laplacian Filtered Image", denoisedImage);
        HighGui.waitKey(0);
    }
}
