/*
Q6. Implement Abstract Factory for creating related camera objects.

👉 Description:
   The Abstract Factory pattern creates families of related objects without specifying their classes.
*/

interface PhotoCapturer { void capturePhoto(); }
interface VideoRecorder { void recordVideo(); }

interface MobileCameraFactory {
    PhotoCapturer createPhotoCapturer();
    VideoRecorder createVideoRecorder();
}

// High-resolution factory
class HighResPhotoCapturer implements PhotoCapturer {
    public void capturePhoto() { System.out.println("Capturing 108MP photo..."); }
}
class HighResVideoRecorder implements VideoRecorder {
    public void recordVideo() { System.out.println("Recording 8K video..."); }
}
class HighResolutionCameraFactory implements MobileCameraFactory {
    public PhotoCapturer createPhotoCapturer() { return new HighResPhotoCapturer(); }
    public VideoRecorder createVideoRecorder() { return new HighResVideoRecorder(); }
}

// Standard factory
class StdPhotoCapturer implements PhotoCapturer {
    public void capturePhoto() { System.out.println("Capturing 12MP photo..."); }
}
class StdVideoRecorder implements VideoRecorder {
    public void recordVideo() { System.out.println("Recording 1080p video..."); }
}
class StandardCameraFactory implements MobileCameraFactory {
    public PhotoCapturer createPhotoCapturer() { return new StdPhotoCapturer(); }
    public VideoRecorder createVideoRecorder() { return new StdVideoRecorder(); }
}

public class AbstractFactoryDemo {
    public static void main(String[] args) {
        MobileCameraFactory factory = new HighResolutionCameraFactory();
        factory.createPhotoCapturer().capturePhoto();
        factory.createVideoRecorder().recordVideo();
    }
}
