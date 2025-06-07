package dev.alphaspiderman;

import javax.swing.*;
import java.awt.*;

public class MainGUI extends JFrame {
    private final String imagePath = "src/main/resources/assets/images/SampleImage.jpg";
    private final String videoPath = "src/main/resources/assets/videos/sample.webm";

    public MainGUI() {
        setTitle("Basic Computer Vision Operations");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 600);
        setLayout(new GridLayout(0, 1, 10, 10));

        JButton btnReadDisplayImage = new JButton("Read and Display Image");
        btnReadDisplayImage.addActionListener(e -> new BasicOperations().readAndDisplayImage(imagePath));
        add(btnReadDisplayImage);

        JButton btnPlayVideo = new JButton("Play Video Frame by Frame");
        btnPlayVideo.addActionListener(e -> new BasicOperations().playVideoFrameByFrame(videoPath));
        add(btnPlayVideo);

        JButton btnNegative = new JButton("Apply Negative Transformation");
        btnNegative.addActionListener(e -> new IntensityTransformations().applyNegativeTransformation(imagePath));
        add(btnNegative);

        JButton btnLog = new JButton("Apply Log Transformation");
        btnLog.addActionListener(e -> new IntensityTransformations().applyLogTransformation(imagePath));
        add(btnLog);

        JButton btnGrayLevelSlicing = new JButton("Apply Gray Level Slicing");
        btnGrayLevelSlicing.addActionListener(e -> new ImageEnhancement().applyGrayLevelSlicing(imagePath));
        add(btnGrayLevelSlicing);

        JButton btnHistEq = new JButton("Apply Histogram Equalization");
        btnHistEq.addActionListener(e -> new ImageEnhancement().applyHistogramEqualization(imagePath));
        add(btnHistEq);

        JButton btnMeanFilter = new JButton("Apply Mean Filter");
        btnMeanFilter.addActionListener(e -> new ImageDenoising().applyMeanFilter(imagePath));
        add(btnMeanFilter);

        JButton btnMedianFilter = new JButton("Apply Median Filter");
        btnMedianFilter.addActionListener(e -> new ImageDenoising().applyMedianFilter(imagePath));
        add(btnMedianFilter);

        JButton btnLaplacianFilter = new JButton("Apply Laplacian Filter");
        btnLaplacianFilter.addActionListener(e -> new ImageDenoising().applyLaplacianFilter(imagePath));
        add(btnLaplacianFilter);

        JButton btnRotate = new JButton("Apply Rotation");
        btnRotate.addActionListener(e -> new GeometricTransformations().applyRotation(imagePath));
        add(btnRotate);

        JButton btnScale = new JButton("Apply Scaling");
        btnScale.addActionListener(e -> new GeometricTransformations().applyScaling(imagePath));
        add(btnScale);

        JButton btnTranslate = new JButton("Apply Translation");
        btnTranslate.addActionListener(e -> new GeometricTransformations().applyTranslation(imagePath));
        add(btnTranslate);

        JButton btnShear = new JButton("Apply Shear");
        btnShear.addActionListener(e -> new GeometricTransformations().applyShear(imagePath));
        add(btnShear);
    }

    public static void main(String[] args) {
        // Load OpenCV
        nu.pattern.OpenCV.loadLocally();
        SwingUtilities.invokeLater(() -> {
            MainGUI gui = new MainGUI();
            gui.setVisible(true);
        });
    }
}
