public class ExcelDocument extends Document {
    public ExcelDocument(String name, long sizeInBytes) {
        super(name, sizeInBytes, "xlsx");
    }

    @Override
    public void specificOperation(User user) {
        System.out.println("ExcelDocument specific calculation / formula support for " + getName());
    }
}
