import java.time.LocalDateTime;
import java.util.Map;
import java.util.HashMap;

public class Metadata {
    private long sizeInBytes;
    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;
    private String format;
    private Map<String, String> extra;  // các metadata mở rộng

    public Metadata(long sizeInBytes, LocalDateTime createdAt, String format) {
        this.sizeInBytes = sizeInBytes;
        this.createdAt = createdAt;
        this.modifiedAt = createdAt;
        this.format = format;
        this.extra = new HashMap<>();
    }

    public long getSizeInBytes() {
        return sizeInBytes;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public LocalDateTime getModifiedAt() {
        return modifiedAt;
    }
    public String getFormat() {
        return format;
    }
    public Map<String, String> getExtra() {
        return extra;
    }

    public void setSizeInBytes(long sizeInBytes) {
        this.sizeInBytes = sizeInBytes;
        this.modifiedAt = LocalDateTime.now();
    }
    public void setFormat(String format) {
        this.format = format;
        this.modifiedAt = LocalDateTime.now();
    }
    public void addExtra(String key, String value) {
        extra.put(key, value);
        this.modifiedAt = LocalDateTime.now();
    }
}
