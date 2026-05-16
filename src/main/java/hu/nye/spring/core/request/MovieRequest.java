package hu.nye.spring.core.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

public class MovieRequest {

    @NotEmpty
    private String title;

    @NotEmpty
    private String director;

    @Positive
    private int duration;

    public MovieRequest() {
    }

    public MovieRequest(String title, String director, int duration) {
        this.title = title;
        this.director = director;
        this.duration = duration;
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

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String title;
        private String director;
        private int duration;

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

        public MovieRequest build() {
            return new MovieRequest(title, director, duration);
        }
    }
}