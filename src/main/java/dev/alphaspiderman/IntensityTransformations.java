package dev.alphaspiderman;

import org.opencv.core.Core;
import org.opencv.core.CvType;
import org.opencv.core.Mat;
import org.opencv.core.Scalar;
import org.opencv.highgui.HighGui;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

public class IntensityTransformations {

    public void applyNegativeTransformation(String imagePath) {
        System.out.println("Applying negative transformation on image: " + imagePath);
        Mat loadedImage = Imgcodecs.imread(imagePath);
        if (loadedImage.empty()) {
            System.out.println("Error: Could not load image at " + imagePath);
            return;
        }

        Mat grayImage = new Mat();
        Imgproc.cvtColor(loadedImage, grayImage, Imgproc.COLOR_BGR2GRAY);

        Mat negativeImage = new Mat();
        Core.bitwise_not(grayImage, negativeImage);

        HighGui.imshow("Negative Image", negativeImage);
        HighGui.waitKey(1);
    }

    public void applyLogTransformation(String imagePath) {
        System.out.println("Applying log transformation on image: " + imagePath);
        Mat loadedImage = Imgcodecs.imread(imagePath);
        if (loadedImage.empty()) {
            System.out.println("Error: Could not load image at " + imagePath);
            return;
        }

        Mat grayImage = new Mat();
        Imgproc.cvtColor(loadedImage, grayImage, Imgproc.COLOR_BGR2GRAY);

        Mat floatGrayImage = new Mat();
        grayImage.convertTo(floatGrayImage, CvType.CV_32F);

        Mat logTransformedImage = new Mat();
        Core.add(floatGrayImage, Scalar.all(1e-5), floatGrayImage);
        Core.log(floatGrayImage, logTransformedImage);

        Core.normalize(logTransformedImage, logTransformedImage, 0, 255, Core.NORM_MINMAX, CvType.CV_8U);

        HighGui.imshow("Log Transformed Image", logTransformedImage);
        HighGui.waitKey(1);
    }
}
