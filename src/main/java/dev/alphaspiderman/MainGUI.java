package dev.alphaspiderman;

import javax.swing.*;
import java.awt.*;

public class MainGUI extends JFrame {
    private JTextField imagePathField;
    private JTextField videoPathField;
    private JPanel centerPanel;
    private CardLayout cardLayout;

    public MainGUI() {
        setTitle("Basic Computer Vision Operations");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 700);
        setLayout(new BorderLayout(10, 10));

        // Top panel for path input
        JPanel pathPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        pathPanel.setBorder(BorderFactory.createTitledBorder("Input Paths"));
        pathPanel.add(new JLabel("Image Path:"));
        imagePathField = new JTextField("D:\\SampleImage.jpg");
        pathPanel.add(imagePathField);
        pathPanel.add(new JLabel("Video Path:"));
        videoPathField = new JTextField("D:\\sample.webm");
        pathPanel.add(videoPathField);
        add(pathPanel, BorderLayout.NORTH);

        // Group selection panel
        JPanel groupPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        String[] groups = { "Basic Operations", "Edge Detection", "Intensity Transformations", "Image Enhancement",
                "Image Denoising",
                "Geometric Transformations" };
        JComboBox<String> groupComboBox = new JComboBox<>(groups);
        groupPanel.add(new JLabel("Select Operation Group:"));
        groupPanel.add(groupComboBox);
        add(groupPanel, BorderLayout.SOUTH);

        // Center panel with CardLayout for operation groups
        cardLayout = new CardLayout();
        centerPanel = new JPanel(cardLayout);

        // BasicOperations Panel
        JPanel basicOpsPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        JButton btnReadDisplayImage = new JButton("Read and Display Image");
        btnReadDisplayImage.addActionListener(e -> new BasicOperations().readAndDisplayImage(imagePathField.getText()));
        basicOpsPanel.add(btnReadDisplayImage);
        JButton btnPlayVideo = new JButton("Play Video Frame by Frame");
        btnPlayVideo.addActionListener(e -> new BasicOperations().playVideoFrameByFrame(videoPathField.getText()));
        basicOpsPanel.add(btnPlayVideo);
        centerPanel.add(basicOpsPanel, "Basic Operations");

        // EdgeDetection Panel
        JPanel edgeDetectionPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        JButton btnCanny = new JButton("Apply Canny Edge Detection");
        btnCanny.addActionListener(e -> new EdgeDetection().applyCannyEdgeDetection(imagePathField.getText()));
        edgeDetectionPanel.add(btnCanny);
        JButton btnSobel = new JButton("Apply Sobel Edge Detection");
        btnSobel.addActionListener(e -> new EdgeDetection().applySobelEdgeDetection(imagePathField.getText()));
        edgeDetectionPanel.add(btnSobel);
        centerPanel.add(edgeDetectionPanel, "Edge Detection");

        // IntensityTransformations Panel
        JPanel intensityPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        JButton btnNegative = new JButton("Apply Negative Transformation");
        btnNegative.addActionListener(
                e -> new IntensityTransformations().applyNegativeTransformation(imagePathField.getText()));
        intensityPanel.add(btnNegative);
        JButton btnLog = new JButton("Apply Log Transformation");
        btnLog.addActionListener(e -> new IntensityTransformations().applyLogTransformation(imagePathField.getText()));
        intensityPanel.add(btnLog);
        centerPanel.add(intensityPanel, "Intensity Transformations");

        // ImageEnhancement Panel
        JPanel enhancementPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        JButton btnGrayLevelSlicing = new JButton("Apply Gray Level Slicing");
        btnGrayLevelSlicing
                .addActionListener(e -> new ImageEnhancement().applyGrayLevelSlicing(imagePathField.getText()));
        enhancementPanel.add(btnGrayLevelSlicing);
        JButton btnHistEq = new JButton("Apply Histogram Equalization");
        btnHistEq.addActionListener(e -> new ImageEnhancement().applyHistogramEqualization(imagePathField.getText()));
        enhancementPanel.add(btnHistEq);
        centerPanel.add(enhancementPanel, "Image Enhancement");

        // ImageDenoising Panel
        JPanel denoisingPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        JButton btnMeanFilter = new JButton("Apply Mean Filter");
        btnMeanFilter.addActionListener(e -> new ImageDenoising().applyMeanFilter(imagePathField.getText()));
        denoisingPanel.add(btnMeanFilter);
        JButton btnMedianFilter = new JButton("Apply Median Filter");
        btnMedianFilter.addActionListener(e -> new ImageDenoising().applyMedianFilter(imagePathField.getText()));
        denoisingPanel.add(btnMedianFilter);
        JButton btnLaplacianFilter = new JButton("Apply Laplacian Filter");
        btnLaplacianFilter.addActionListener(e -> new ImageDenoising().applyLaplacianFilter(imagePathField.getText()));
        denoisingPanel.add(btnLaplacianFilter);
        centerPanel.add(denoisingPanel, "Image Denoising");

        // GeometricTransformations Panel
        JPanel geometricPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        JButton btnRotate = new JButton("Apply Rotation");
        btnRotate.addActionListener(e -> new GeometricTransformations().applyRotation(imagePathField.getText()));
        geometricPanel.add(btnRotate);
        JButton btnScale = new JButton("Apply Scaling");
        btnScale.addActionListener(e -> new GeometricTransformations().applyScaling(imagePathField.getText()));
        geometricPanel.add(btnScale);
        JButton btnTranslate = new JButton("Apply Translation");
        btnTranslate.addActionListener(e -> new GeometricTransformations().applyTranslation(imagePathField.getText()));
        geometricPanel.add(btnTranslate);
        JButton btnShear = new JButton("Apply Shear");
        btnShear.addActionListener(e -> new GeometricTransformations().applyShear(imagePathField.getText()));
        geometricPanel.add(btnShear);
        centerPanel.add(geometricPanel, "Geometric Transformations");

        add(centerPanel, BorderLayout.CENTER);

        // ComboBox listener to switch operation group
        groupComboBox.addActionListener(e -> {
            String selected = (String) groupComboBox.getSelectedItem();
            cardLayout.show(centerPanel, selected);
        });
        // Show the first group by default
        cardLayout.show(centerPanel, groups[0]);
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
