package Super.URL.model;

import java.time.Instant;

import jakarta.persistence.*;

@Entity
public class Link {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String shortUrl;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String longUrl;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    private Instant expiresAt;

    @Column(nullable = false)
    private Long hits = 0L;

    protected Link(){}

    public Link(String smolUrl, String bigUrl, Instant expiry){
        this.shortUrl = smolUrl;
        this.longUrl = bigUrl;
        this.expiresAt = expiry;
    }

    @PrePersist
    void onCreate() {
        if (createdAt == null) {
            createdAt = Instant.now();
        }
        if (hits == null) {
            hits = 0L;
        }
    }

    public Long getId() {
        return id;
    }
    public String getShortUrl() {
        return shortUrl;
    }
    public String getLongUrl() {
        return longUrl;
    }
    public Instant getCreatedAt() {
        return createdAt;
    }
    public Instant getExpiresAt() {
        return expiresAt;
    }
    public Long getHits() {
        return hits;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public void setShortUrl(String shortUrl) {
        this.shortUrl = shortUrl;
    }
    public void setLongUrl(String longUrl) {
        this.longUrl = longUrl;
    }
    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
    public void setExpiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
    }
    public void setHits(Long hits) {
        this.hits = hits;
    }
}
