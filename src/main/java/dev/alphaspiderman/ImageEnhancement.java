package dev.alphaspiderman;

import org.opencv.core.Mat;
import org.opencv.highgui.HighGui;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

public class ImageEnhancement {
    public void applyGrayLevelSlicing(String imagePath) {
        System.out.println("Applying Gray Level Slicing on image: " + imagePath);
        Mat loadedImage = Imgcodecs.imread(imagePath);
        if (loadedImage.empty()) {
            System.out.println("Error: Could not load image at " + imagePath);
            return;
        }

        Mat grayImage = new Mat();
        Imgproc.cvtColor(loadedImage, grayImage, Imgproc.COLOR_BGR2GRAY);

        Mat slicedImage = new Mat(grayImage.size(), grayImage.type());
        for (int i = 0; i < grayImage.rows(); i++) {
            for (int j = 0; j < grayImage.cols(); j++) {
                double[] pixelValue = grayImage.get(i, j);
                if (pixelValue[0] >= 100 && pixelValue[0] <= 150) {
                    slicedImage.put(i, j, 255);
                } else {
                    slicedImage.put(i, j, 0);
                }
            }
        }

        HighGui.imshow("Sliced Image", slicedImage);
        HighGui.waitKey(1);
    }

    public void applyHistogramEqualization(String imagePath) {
        System.out.println("Applying Histogram Equalization on image: " + imagePath);
        Mat loadedImage = Imgcodecs.imread(imagePath);
        if (loadedImage.empty()) {
            System.out.println("Error: Could not load image at " + imagePath);
            return;
        }

        Mat grayImage = new Mat();
        Imgproc.cvtColor(loadedImage, grayImage, Imgproc.COLOR_BGR2GRAY);

        Mat equalizedImage = new Mat();
        Imgproc.equalizeHist(grayImage, equalizedImage);

        HighGui.imshow("Equalized Image", equalizedImage);
        HighGui.waitKey(1);
    }
}
