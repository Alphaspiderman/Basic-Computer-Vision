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

        // BasicOperations Panel
        JPanel basicOpsPanel = new JPanel(new GridLayout(0, 2, 5, 5));
        basicOpsPanel.setBorder(BorderFactory.createTitledBorder("Basic Operations"));
        JButton btnReadDisplayImage = new JButton("Read and Display Image");
        btnReadDisplayImage.addActionListener(e -> new BasicOperations().readAndDisplayImage(imagePath));
        basicOpsPanel.add(btnReadDisplayImage);
        JButton btnPlayVideo = new JButton("Play Video Frame by Frame");
        btnPlayVideo.addActionListener(e -> new BasicOperations().playVideoFrameByFrame(videoPath));
        basicOpsPanel.add(btnPlayVideo);
        add(basicOpsPanel);

        // IntensityTransformations Panel
        JPanel intensityPanel = new JPanel(new GridLayout(0, 2, 5, 5));
        intensityPanel.setBorder(BorderFactory.createTitledBorder("Intensity Transformations"));
        JButton btnNegative = new JButton("Apply Negative Transformation");
        btnNegative.addActionListener(e -> new IntensityTransformations().applyNegativeTransformation(imagePath));
        intensityPanel.add(btnNegative);
        JButton btnLog = new JButton("Apply Log Transformation");
        btnLog.addActionListener(e -> new IntensityTransformations().applyLogTransformation(imagePath));
        intensityPanel.add(btnLog);
        add(intensityPanel);

        // ImageEnhancement Panel
        JPanel enhancementPanel = new JPanel(new GridLayout(0, 2, 5, 5));
        enhancementPanel.setBorder(BorderFactory.createTitledBorder("Image Enhancement"));
        JButton btnGrayLevelSlicing = new JButton("Apply Gray Level Slicing");
        btnGrayLevelSlicing.addActionListener(e -> new ImageEnhancement().applyGrayLevelSlicing(imagePath));
        enhancementPanel.add(btnGrayLevelSlicing);
        JButton btnHistEq = new JButton("Apply Histogram Equalization");
        btnHistEq.addActionListener(e -> new ImageEnhancement().applyHistogramEqualization(imagePath));
        enhancementPanel.add(btnHistEq);
        add(enhancementPanel);

        // ImageDenoising Panel
        JPanel denoisingPanel = new JPanel(new GridLayout(0, 2, 5, 5));
        denoisingPanel.setBorder(BorderFactory.createTitledBorder("Image Denoising"));
        JButton btnMeanFilter = new JButton("Apply Mean Filter");
        btnMeanFilter.addActionListener(e -> new ImageDenoising().applyMeanFilter(imagePath));
        denoisingPanel.add(btnMeanFilter);
        JButton btnMedianFilter = new JButton("Apply Median Filter");
        btnMedianFilter.addActionListener(e -> new ImageDenoising().applyMedianFilter(imagePath));
        denoisingPanel.add(btnMedianFilter);
        JButton btnLaplacianFilter = new JButton("Apply Laplacian Filter");
        btnLaplacianFilter.addActionListener(e -> new ImageDenoising().applyLaplacianFilter(imagePath));
        denoisingPanel.add(btnLaplacianFilter);
        add(denoisingPanel);

        // GeometricTransformations Panel
        JPanel geometricPanel = new JPanel(new GridLayout(0, 2, 5, 5));
        geometricPanel.setBorder(BorderFactory.createTitledBorder("Geometric Transformations"));
        JButton btnRotate = new JButton("Apply Rotation");
        btnRotate.addActionListener(e -> new GeometricTransformations().applyRotation(imagePath));
        geometricPanel.add(btnRotate);
        JButton btnScale = new JButton("Apply Scaling");
        btnScale.addActionListener(e -> new GeometricTransformations().applyScaling(imagePath));
        geometricPanel.add(btnScale);
        JButton btnTranslate = new JButton("Apply Translation");
        btnTranslate.addActionListener(e -> new GeometricTransformations().applyTranslation(imagePath));
        geometricPanel.add(btnTranslate);
        JButton btnShear = new JButton("Apply Shear");
        btnShear.addActionListener(e -> new GeometricTransformations().applyShear(imagePath));
        geometricPanel.add(btnShear);
        add(geometricPanel);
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
