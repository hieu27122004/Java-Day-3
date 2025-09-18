public class PDFDocument extends Document {
    public PDFDocument(String name, long sizeInBytes) {
        super(name, sizeInBytes, "pdf");
    }

    @Override
    public void specificOperation(User user) {
        System.out.println("Performing PDF‑specific operation for " + getName());
    }

}
