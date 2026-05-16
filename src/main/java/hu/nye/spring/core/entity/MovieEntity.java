package hu.nye.spring.core.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class MovieEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title;

    private String director;

    private int duration;

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<ScreeningEntity> screenings;

    public MovieEntity() {
    }

    public MovieEntity(Long id, String title, String director, int duration, List<ScreeningEntity> screenings) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.duration = duration;
        this.screenings = screenings;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public List<ScreeningEntity> getScreenings() {
        return screenings;
    }

    public void setScreenings(List<ScreeningEntity> screenings) {
        this.screenings = screenings;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private String title;
        private String director;
        private int duration;
        private List<ScreeningEntity> screenings;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder director(String director) {
            this.director = director;
            return this;
        }

        public Builder duration(int duration) {
            this.duration = duration;
            return this;
        }

        public Builder screenings(List<ScreeningEntity> screenings) {
            this.screenings = screenings;
            return this;
        }

        public MovieEntity build() {
            return new MovieEntity(id, title, director, duration, screenings);
        }
    }
}