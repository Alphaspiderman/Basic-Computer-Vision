package dev.alphaspiderman;

import org.opencv.core.Mat;
import org.opencv.highgui.HighGui;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.videoio.VideoCapture;

public class BasicOperations {

    public void readAndDisplayImage(String filePath) {
        Mat image = Imgcodecs.imread(filePath);

        if (image.empty()) {
            System.out.println("Could not read the image: " + filePath);
            return;
        }

        HighGui.imshow("Image", image);
        HighGui.waitKey(1);
    }

    public void playVideoFrameByFrame(String videoPath) {
        new Thread(() -> {
            Mat frame = new Mat();
            VideoCapture capture = new VideoCapture(videoPath);

            if (!capture.isOpened()) {
                System.out.println("Error: Could not open video file: " + videoPath);
                return;
            }

            while (true) {
                if (!capture.read(frame)) {
                    System.out.println("End of video or error reading frame.");
                    break;
                }

                HighGui.imshow("Video Frame", frame);
                if (HighGui.waitKey(30) >= 0) {
                    break;
                }
            }

            capture.release();
            HighGui.destroyWindow("Video Frame");
        }).start();
    }

}
