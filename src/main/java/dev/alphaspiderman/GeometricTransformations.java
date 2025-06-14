package dev.alphaspiderman;

import org.opencv.core.Mat;
import org.opencv.highgui.HighGui;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

public class GeometricTransformations {
    public void applyRotation(String imagePath) {
        System.out.println("Applying Rotation on image: " + imagePath);
        Mat loadedImage = Imgcodecs.imread(imagePath);
        if (loadedImage.empty()) {
            System.out.println("Error: Could not load image at " + imagePath);
            return;
        }

        Mat rotationMatrix = Imgproc.getRotationMatrix2D(
                new org.opencv.core.Point(loadedImage.cols() / 2, loadedImage.rows() / 2),
                45, 1);

        Mat rotatedImage = new Mat();
        Imgproc.warpAffine(loadedImage, rotatedImage, rotationMatrix, loadedImage.size());
        HighGui.imshow("Rotated Image", rotatedImage);
        HighGui.waitKey(1);

    }

    public void applyScaling(String imagePath) {
        System.out.println("Applying Scaling on image: " + imagePath);
        Mat loadedImage = Imgcodecs.imread(imagePath);
        if (loadedImage.empty()) {
            System.out.println("Error: Could not load image at " + imagePath);
            return;
        }

        Mat scaledImage = new Mat();
        Imgproc.resize(loadedImage, scaledImage,
                new org.opencv.core.Size(loadedImage.cols() * 0.5, loadedImage.rows() * 0.5));
        HighGui.imshow("Scaled Image", scaledImage);
        HighGui.waitKey(1);
    }

    public void applyTranslation(String imagePath) {
        System.out.println("Applying Translation on image: " + imagePath);
        Mat loadedImage = Imgcodecs.imread(imagePath);
        if (loadedImage.empty()) {
            System.out.println("Error: Could not load image at " + imagePath);
            return;
        }

        Mat translationMatrix = Imgproc.getRotationMatrix2D(
                new org.opencv.core.Point(loadedImage.cols() / 2, loadedImage.rows() / 2),
                0, 1);
        translationMatrix.put(0, 2, -50);
        translationMatrix.put(1, 2, -50);

        Mat translatedImage = new Mat();
        Imgproc.warpAffine(loadedImage, translatedImage, translationMatrix, loadedImage.size());
        HighGui.imshow("Translated Image", translatedImage);
        HighGui.waitKey(1);
    }

    public void applyShear(String imagePath) {
        System.out.println("Applying Shear on image: " + imagePath);
        Mat loadedImage = Imgcodecs.imread(imagePath);
        if (loadedImage.empty()) {
            System.out.println("Error: Could not load image at " + imagePath);
            return;
        }

        Mat shearMatrix = new Mat(2, 3, org.opencv.core.CvType.CV_32F);
        shearMatrix.put(0, 0, 1);
        shearMatrix.put(0, 1, 0.5);
        shearMatrix.put(1, 0, 0);
        shearMatrix.put(1, 1, 1);
        shearMatrix.put(0, 2, 0);
        shearMatrix.put(1, 2, 0);
        Mat shearedImage = new Mat();
        Imgproc.warpAffine(loadedImage, shearedImage, shearMatrix, loadedImage.size());
        HighGui.imshow("Sheared Image", shearedImage);
        HighGui.waitKey(1);
    }
}
