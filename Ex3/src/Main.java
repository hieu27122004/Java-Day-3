public class Main {
    public static void main(String[] args) {
        User Tran = new User("u1", "Tran");
        Tran.grantPermission(Permission.READ);
        Tran.grantPermission(Permission.WRITE);
        Tran.grantPermission(Permission.CONVERT);
        Tran.grantPermission(Permission.COMPRESS);

        User Hieu = new User("u2", "Hieu");
        Hieu.grantPermission(Permission.READ);

        DocumentRepository repo = new DocumentRepository();

        Document pdf = new PDFDocument("Report", 10000);
        repo.addDocument(pdf);

        Document img = new ImageDocument("Photo", 500000);
        repo.addDocument(img);

        try {
            pdf.write(Tran, "This is the content of the PDF report.");
            pdf.read(Tran);
            pdf.convert(Tran, "docx");
            pdf.compress(Tran);
            pdf.extractMetadata(Tran);
            pdf.specificOperation(Tran);
        } catch (SecurityException se) {
            System.out.println("Security error: " + se.getMessage());
        }

        try {
            pdf.write(Hieu, "Trying to write as Hieu");
        } catch (SecurityException se) {
            System.out.println("Security error (as expected): " + se.getMessage());
        }

        System.out.println("Search for 'report':");
        for (Document d : repo.search("report")) {
            System.out.println("  Found: " + d.getName() + " (id=" + d.getDocumentId() + ")");
        }

        System.out.println("Versions of PDF document:");
        for (Version v : pdf.getVersions()) {
            System.out.println("  version " + v.getVersionNumber() + " by " +
                    (v.getAuthor() != null ? v.getAuthor().getName() : "unknown") +
                    " at " + v.getTimestamp());
        }
    }
}
