import java.time.LocalDateTime;

public class Version {
    private int versionNumber;
    private String content;
    private LocalDateTime timestamp;
    private User author;

    public Version(int versionNumber, String content, User author) {
        this.versionNumber = versionNumber;
        this.content = content;
        this.author = author;
        this.timestamp = LocalDateTime.now();
    }

    public int getVersionNumber() {
        return versionNumber;
    }
    public String getContent() {
        return content;
    }
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    public User getAuthor() {
        return author;
    }
}
