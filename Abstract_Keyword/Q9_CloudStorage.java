// Q9. Cloud Storage Management

abstract class CloudFile {
    public static final double MAX_SIZE_MB = 500;   // set by the application, constant

    private final String fileName;
    protected final double sizeMB;

    CloudFile(String fileName, double sizeMB) {
        this.fileName = fileName;
        this.sizeMB = sizeMB;
    }

    double getSizeMB() { return sizeMB; }

    // cost depends on file category
    abstract double calculateStorageCost();

    // common validation, cannot be changed by subclasses
    final boolean validate() {
        boolean ok = sizeMB > 0 && sizeMB <= MAX_SIZE_MB;
        System.out.println("  " + fileName + " (" + sizeMB + " MB): "
                + (ok ? "valid" : "REJECTED, exceeds " + MAX_SIZE_MB + " MB limit"));
        return ok;
    }

    final void showCost() {
        System.out.println(getClass().getSimpleName() + " " + fileName);
        if (validate()) {
            System.out.println("  Storage cost: Rs." + calculateStorageCost());
        }
    }
}

class ImageFile extends CloudFile {
    ImageFile(String name, double size) { super(name, size); }

    @Override
    double calculateStorageCost() { return sizeMB * 0.50; }
}

class VideoFile extends CloudFile {
    VideoFile(String name, double size) { super(name, size); }

    @Override
    double calculateStorageCost() { return sizeMB * 1.20; }
}

class DocumentFile extends CloudFile {
    DocumentFile(String name, double size) { super(name, size); }

    @Override
    double calculateStorageCost() { return sizeMB * 0.20; }
}

public class Q9_CloudStorage {
    public static void main(String[] args) {
        CloudFile[] files = {
            new ImageFile("photo.jpg", 12),
            new VideoFile("lecture.mp4", 350),
            new DocumentFile("notes.pdf", 5),
            new VideoFile("movie.mkv", 900)          // too large
        };
        for (CloudFile f : files) {
            f.showCost();
        }
    }
}
