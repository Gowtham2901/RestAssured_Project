package payload;

public class PlaylistRequest {
    private String name;
    private String description;
    private boolean _public;

    public PlaylistRequest(String name, String description, boolean _public) {
        this.name = name;
        this.description = description;
        this._public = _public;
    }

    // getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public boolean isPublic() { return _public; }
    public void setPublic(boolean _public) { this._public = _public; }
}
