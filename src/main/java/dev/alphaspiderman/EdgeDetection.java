package dev.alphaspiderman;

import org.opencv.core.Core;
import org.opencv.core.CvType;
import org.opencv.core.Mat;
import org.opencv.highgui.HighGui;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

public class EdgeDetection {
    public void applyCannyEdgeDetection(String imagePath) {
        System.out.println("Applying Canny Edge Detection on image: " + imagePath);
        Mat loadedImage = Imgcodecs.imread(imagePath);
        if (loadedImage.empty()) {
            System.out.println("Error: Could not load image at " + imagePath);
            return;
        }

        Mat grayImage = new Mat();
        Imgproc.cvtColor(loadedImage, grayImage, Imgproc.COLOR_BGR2GRAY);

        Mat edges = new Mat();
        Imgproc.Canny(grayImage, edges, 100, 200);

        HighGui.imshow("Canny Edges", edges);
        HighGui.waitKey(1);
    }

    public void applySobelEdgeDetection(String imagePath) {
        System.out.println("Applying Sobel Edge Detection on image: " + imagePath);
        Mat loadedImage = Imgcodecs.imread(imagePath);
        if (loadedImage.empty()) {
            System.out.println("Error: Could not load image at " + imagePath);
            return;
        }

        Mat grayImage = new Mat();
        Imgproc.cvtColor(loadedImage, grayImage, Imgproc.COLOR_BGR2GRAY);

        Mat sobelX = new Mat();
        Mat sobelY = new Mat();
        Imgproc.Sobel(grayImage, sobelX, CvType.CV_64F, 1, 0);
        Imgproc.Sobel(grayImage, sobelY, CvType.CV_64F, 0, 1);

        Mat absSobelX = new Mat();
        Mat absSobelY = new Mat();
        Core.convertScaleAbs(sobelX, absSobelX);
        Core.convertScaleAbs(sobelY, absSobelY);

        Mat sobelEdges = new Mat();
        Core.addWeighted(absSobelX, 0.5, absSobelY, 0.5, 0, sobelEdges);

        HighGui.imshow("Sobel Edges", sobelEdges);
        HighGui.waitKey(1);
    }
}
