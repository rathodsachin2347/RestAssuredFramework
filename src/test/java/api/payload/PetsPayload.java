package api.payload;

import java.util.List;  // ← just add this import

public class PetsPayload {
    // pet payload
    private int id;
    private Category category;
    private String name;
    private List<String> photoUrls;  // String[] → List<String>
    private List<Tag> tags;          //Tag[]    → List<Tag>
    private String status;

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public Category getCategory() {
        return category;
    }
    public void setCategory(Category category) {
        this.category = category;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public List<String> getPhotoUrls() {         //  String[] → List<String>
        return photoUrls;
    }
    public void setPhotoUrls(List<String> photoUrls) {  //  String[] → List<String>
        this.photoUrls = photoUrls;
    }
    public List<Tag> getTags() {                 // Tag[] → List<Tag>
        return tags;
    }
    public void setTags(List<Tag> tags) {        // Tag[] → List<Tag>
        this.tags = tags;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}