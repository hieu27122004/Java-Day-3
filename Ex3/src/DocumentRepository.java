import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class DocumentRepository {
    private List<Document> documents;

    public DocumentRepository() {
        this.documents = new ArrayList<>();
    }

    public void addDocument(Document doc) {
        documents.add(doc);
    }

    public Document findById(String documentId) {
        for (Document d : documents) {
            if (d.getDocumentId().equals(documentId)) {
                return d;
            }
        }
        return null;
    }

    public List<Document> search(String keyword) {
        return documents.stream()
                .filter(doc -> doc.matches(keyword))
                .collect(Collectors.toList());
    }

    public List<Document> listAll() {
        return new ArrayList<>(documents);
    }
}
