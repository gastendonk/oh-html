package ohhtml.toc;

import java.util.List;
import java.util.Set;

/**
 * Minerva PageData class
 */
public class TocEntry {
    private String id;
    private String title;
    private Set<String> labels;
    private List<String> helpKeys;
    private List<TocEntry> subpages;
    private List<String> links;

    public TocEntry() {
    }
    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

     
    public Set<String> getLabels() {
        return labels;
    }

    public void setLabels(Set<String> labels) {
        this.labels = labels;
    }

    public List<String> getHelpKeys() {
        return helpKeys;
    }

    public void setHelpKeys(List<String> helpKeys) {
        this.helpKeys = helpKeys;
    }

    public List<TocEntry> getSubpages() {
        return subpages;
    }

    public void setSubpages(List<TocEntry> subpages) {
        this.subpages = subpages;
    }

    public void setLinks(List<String> links) {
        this.links = links;
    }

    /**
     * @return cross-book links, format: book folder + "/" + page ID
     */
    public List<String> getLinks() {
        return links;
    }
}
