package Models;

import DataStructures.MyLinkedList;

public class Election {

    private ElectionType type;
    private String location;
    private int year;
    private int seats;

    private MyLinkedList<Candidate> candidates;

    public Election(ElectionType type, String location, int year, int seats) {
        this.type = type;
        this.location = location;
        this.year = year;
        this.seats = seats;
        this.candidates = new MyLinkedList<>();
    }

    public void addCandidate(Candidate candidate) {
        candidates.add(candidate);
    }

    public MyLinkedList<Candidate> getCandidates() {
        return candidates;
    }

    public void setCandidates(MyLinkedList<Candidate> candidates) {
        this.candidates = candidates;
    }

    public ElectionType getType() {
        return type;
    }

    public void setType(ElectionType type) {
        this.type = type;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    @Override
    public String toString() {
        return "Election{" +
                "type=" + type +
                ", location='" + location + '\'' +
                ", year=" + year +
                ", seats=" + seats +
                ", candidates=" + candidates +
                '}';
    }
}
