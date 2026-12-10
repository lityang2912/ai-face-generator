package com.lityang.facebuilder;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class FaceVersion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private FaceSession session;

    private int versionNumber;

    @Column(length = 1000)
    private String description;

    private double scale;
    private String negative;
    private String imagePath;
    private Instant createdAt = Instant.now();

    protected FaceVersion() {}

    public FaceVersion(FaceSession session, int versionNumber, String description,
                       double scale, String negative, String imagePath) {
        this.session = session;
        this.versionNumber = versionNumber;
        this.description = description;
        this.scale = scale;
        this.negative = negative;
        this.imagePath = imagePath;
    }

    public Long getId() { return id; }
    public int getVersionNumber() { return versionNumber; }
    public String getDescription() { return description; }
    public double getScale() { return scale; }
    public String getNegative() { return negative; }
    public String getImagePath() { return imagePath; }
    public Instant getCreatedAt() { return createdAt; }
}