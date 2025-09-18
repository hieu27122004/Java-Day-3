import java.util.List;
import java.util.ArrayList;
import java.util.UUID;

public abstract class Document {
    private String documentId;
    private String name;
    protected Metadata metadata;
    private List<Version> versions;

    public Document(String name, long sizeInBytes, String format) {
        this.documentId = UUID.randomUUID().toString();
        this.name = name;
        this.metadata = new Metadata(sizeInBytes, java.time.LocalDateTime.now(), format);
        this.versions = new ArrayList<>();
        versions.add(new Version(1, "", null));
    }

    public String getDocumentId() {
        return documentId;
    }
    public String getName() {
        return name;
    }
    public Metadata getMetadata() {
        return metadata;
    }

    public List<Version> getVersions() {
        return versions;
    }

    public Version getLatestVersion() {
        if (versions.isEmpty()) return null;
        return versions.get(versions.size() - 1);
    }

    public void read(User user) throws SecurityException {
        AccessControl.checkPermission(user, Permission.READ);
        System.out.println("Reading document: " + name + ", content: " + getLatestVersion().getContent());
    }

    public void write(User user, String newContent) throws SecurityException {
        AccessControl.checkPermission(user, Permission.WRITE);
        int newVersionNumber = getLatestVersion().getVersionNumber() + 1;
        Version v = new Version(newVersionNumber, newContent, user);
        versions.add(v);
        // cập nhật metadata
        metadata.setSizeInBytes(newContent.length());  // giả định mỗi char = 1 byte
        System.out.println("Document written. New version: " + newVersionNumber);
    }

    public void convert(User user, String newFormat) throws SecurityException {
        AccessControl.checkPermission(user, Permission.CONVERT);
        // logic chuyển đổi
        System.out.println("Converting document " + name + " from format " + metadata.getFormat() + " to " + newFormat);
        metadata.setFormat(newFormat);
    }

    public void compress(User user) throws SecurityException {
        AccessControl.checkPermission(user, Permission.COMPRESS);
        long oldSize = metadata.getSizeInBytes();
        long newSize = oldSize / 2;
        metadata.setSizeInBytes(newSize);
        System.out.println("Compressed document: size " + oldSize + " -> " + newSize);
    }

    public void extractMetadata(User user) throws SecurityException {
        AccessControl.checkPermission(user, Permission.READ);
        System.out.println("Metadata of document " + name + ":");
        System.out.println("  Format: " + metadata.getFormat());
        System.out.println("  Size: " + metadata.getSizeInBytes());
        System.out.println("  Created at: " + metadata.getCreatedAt());
        System.out.println("  Modified at: " + metadata.getModifiedAt());
        if (!metadata.getExtra().isEmpty()) {
            System.out.println("  Extra metadata:");
            metadata.getExtra().forEach((k,v) -> System.out.println("    " + k + ": " + v));
        }
    }

    // Tìm kiếm
    public boolean matches(String keyword) {
        // tìm trong tên
        if (name.toLowerCase().contains(keyword.toLowerCase())) {
            return true;
        }
        // tìm trong content của version mới nhất
        if (getLatestVersion().getContent().toLowerCase().contains(keyword.toLowerCase())) {
            return true;
        }
        // có thể thêm tìm trong metadata.extra nếu muốn
        for (String v : metadata.getExtra().values()) {
            if (v.toLowerCase().contains(keyword.toLowerCase())) {
                return true;
            }
        }
        return false;
    }
    public abstract void specificOperation(User user);
}
