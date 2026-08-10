package com.ads.gateway.mystudentmgmtapp.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "transcript")
public class Transcript {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transcript_id")
    private long transcriptId;

    @Column(name = "degree_title", nullable = false, length = 100)
    private String degreeTitle;

    public Transcript() {
    }

    public Transcript(String degreeTitle) {
        this.degreeTitle = degreeTitle;
    }

    public long getTranscriptId() {
        return transcriptId;
    }

    public void setTranscriptId(long transcriptId) {
        this.transcriptId = transcriptId;
    }

    public String getDegreeTitle() {
        return degreeTitle;
    }

    public void setDegreeTitle(String degreeTitle) {
        this.degreeTitle = degreeTitle;
    }

    @Override
    public String toString() {
        return "Transcript{transcriptId=" + transcriptId +
                ", degreeTitle='" + degreeTitle + "'}";
    }
}