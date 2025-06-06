package dev.alphaspiderman;

import org.opencv.core.Core;
import nu.pattern.OpenCV;

public class Main {

    static {
        OpenCV.loadLocally();
    }

    public static void main(String[] args) {
        System.out.println("Welcome to OpenCV Version: " + Core.VERSION);

        String imagePath = "src/main/resources/assets/images/SampleImage.jpg";
        String videoPath = "src/main/resources/assets/videos/sample.webm";

        BasicOperations basicOps = new BasicOperations();
        basicOps.readAndDisplayImage(imagePath);
        basicOps.playVideoFrameByFrame(videoPath);

        IntensityTransformations intensityOps = new IntensityTransformations();
        intensityOps.applyNegativeTransformation(imagePath);
        intensityOps.applyLogTransformation(imagePath);

        ImageEnhancement imageEnhancement = new ImageEnhancement();
        imageEnhancement.applyGrayLevelSlicing(imagePath);
        imageEnhancement.applyHistogramEqualization(imagePath);

        ImageDenoising imageDenoising = new ImageDenoising();
        imageDenoising.applyMeanFilter(imagePath);
        imageDenoising.applyMedianFilter(imagePath);
        imageDenoising.applyLaplacianFilter(imagePath);

        GeometricTransformations geometricTransformations = new GeometricTransformations();
        geometricTransformations.applyRotation(imagePath);
        geometricTransformations.applyScaling(imagePath);
        geometricTransformations.applyTranslation(imagePath);
        geometricTransformations.applyShear(imagePath);

        System.out.println("Operations completed.");
        System.exit(0);
    }
}
