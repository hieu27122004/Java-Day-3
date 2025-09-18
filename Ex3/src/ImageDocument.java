public class ImageDocument extends Document {
    public ImageDocument(String name, long sizeInBytes) {
        super(name, sizeInBytes, "png");
    }

    @Override
    public void specificOperation(User user) {
        System.out.println("ImageDocument specific operation (resize / filter) for " + getName());
    }
}
