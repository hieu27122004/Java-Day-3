public class VideoDocument extends Document {
    public VideoDocument(String name, long sizeInBytes) {
        super(name, sizeInBytes, "mp4");
    }

    @Override
    public void specificOperation(User user) {
        System.out.println("VideoDocument specific operation (transcode / thumbnail) for " + getName());
    }
}
