public class WordDocument extends Document {
    public WordDocument(String name, long sizeInBytes) {
        super(name, sizeInBytes, "docx");
    }

    @Override
    public void specificOperation(User user) {
        System.out.println("WordDocument specific editing features for " + getName());
    }
}
