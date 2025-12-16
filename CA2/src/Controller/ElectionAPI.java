package Controller;

import DataStructures.MyLinkedList;
import Models.*;

public class ElectionAPI {

    private MyLinkedList<Election> elections = new MyLinkedList<>();

    public void addElection(Election election) {
        elections.add(election);
    }

    public MyLinkedList<Election> getAllElections() {
        return elections;
    }

    public Election findElection(ElectionType type, int year) {
        for (int i = 0; i < elections.size(); i++) {
            Election e = elections.get(i);
            if (e.getType() == type && e.getYear() == year) {
                return e;
            }
        }
        return null;
    }

    public boolean deleteElection(ElectionType type, int year) {
        for (int i = 0; i < elections.size(); i++) {
            Election e = elections.get(i);
            if (e.getType() == type && e.getYear() == year) {
                elections.removeAt(i);
                return true;
            }
        }
        return false;
    }

    public boolean addCandidateToElection(ElectionType type, int year, Candidate candidate) {
        Election e = findElection(type, year);
        if (e != null) {
            e.addCandidate(candidate);
            return true;
        }
        return false;
    }

    // ---------------------------------------------------------
    // 🔍 SEARCH / FILTER METHODS (Required by CA spec)
    // ---------------------------------------------------------

    // Search by election type (General, Local, etc.)
    public MyLinkedList<Election> searchByType(ElectionType type) {
        MyLinkedList<Election> results = new MyLinkedList<>();

        for (int i = 0; i < elections.size(); i++) {
            Election e = elections.get(i);
            if (e.getType() == type) {
                results.add(e);
            }
        }
        return results;
    }

    // Search by year
    public MyLinkedList<Election> searchByYear(int year) {
        MyLinkedList<Election> results = new MyLinkedList<>();

        for (int i = 0; i < elections.size(); i++) {
            Election e = elections.get(i);
            if (e.getYear() == year) {
                results.add(e);
            }
        }
        return results;
    }

    // Search by type + year (exact match)
    public MyLinkedList<Election> searchByTypeAndYear(ElectionType type, int year) {
        MyLinkedList<Election> results = new MyLinkedList<>();

        for (int i = 0; i < elections.size(); i++) {
            Election e = elections.get(i);
            if (e.getType() == type && e.getYear() == year) {
                results.add(e);
            }
        }
        return results;
    }

    // Search by a year range (optional, useful for GUI filters)
    public MyLinkedList<Election> searchByYearRange(int startYear, int endYear) {
        MyLinkedList<Election> results = new MyLinkedList<>();

        for (int i = 0; i < elections.size(); i++) {
            Election e = elections.get(i);
            if (e.getYear() >= startYear && e.getYear() <= endYear) {
                results.add(e);
            }
        }
        return results;
    }

    // Search by location (e.g., county for local elections)
    public MyLinkedList<Election> searchByLocation(String location) {
        MyLinkedList<Election> results = new MyLinkedList<>();

        for (int i = 0; i < elections.size(); i++) {
            Election e = elections.get(i);
            if (e.getLocation().equalsIgnoreCase(location)) {
                results.add(e);
            }
        }
        return results;
    }

    // ---------------------------------------------------------
    // ✏️ UPDATE METHODS (Edit election info)
    // ---------------------------------------------------------

    public boolean updateLocation(ElectionType type, int year, String newLocation) {
        Election e = findElection(type, year);
        if (e != null) {
            e.setLocation(newLocation);
            return true;
        }
        return false;
    }

    public boolean updateSeats(ElectionType type, int year, int newSeats) {
        Election e = findElection(type, year);
        if (e != null) {
            e.setSeats(newSeats);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return elections.toString();
    }
}
