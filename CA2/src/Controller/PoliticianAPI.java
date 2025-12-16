package Controller;

import DataStructures.MyLinkedList;
import Models.Politician;

public class PoliticianAPI {

    private MyLinkedList<Politician> politicians = new MyLinkedList<>();

    public void addPolitician(Politician politician) {
        politicians.add(politician);
    }

    public MyLinkedList<Politician> getAllPoliticians() {
        return politicians;
    }

    public Politician findByName(String name) {
        for (int i = 0; i < politicians.size(); i++) {
            Politician p = politicians.get(i);
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }

    public boolean deletePolitician(String name) {
        for (int i = 0; i < politicians.size(); i++) {
            Politician p = politicians.get(i);
            if (p.getName().equalsIgnoreCase(name)) {
                politicians.removeAt(i);
                return true;
            }
        }
        return false;
    }

    public boolean updateParty(String name, String newParty) {
        Politician p = findByName(name);
        if (p != null) {
            p.setParty(newParty);
            return true;
        }
        return false;
    }

    public boolean updateCounty(String name, String newCounty) {
        Politician p = findByName(name);
        if (p != null) {
            p.setCounty(newCounty);
            return true;
        }
        return false;
    }

    // ---------------------------------------------------------
    // 🔍 SEARCH / FILTER METHODS (Required by CA Specification)
    // ---------------------------------------------------------

    // Search by partial name (e.g., "mar" matches "Mary")
    public MyLinkedList<Politician> searchByPartialName(String text) {
        MyLinkedList<Politician> results = new MyLinkedList<>();
        text = text.toLowerCase();

        for (int i = 0; i < politicians.size(); i++) {
            Politician p = politicians.get(i);
            if (p.getName().toLowerCase().contains(text)) {
                results.add(p);
            }
        }
        return results;
    }

    // Search by political party
    public MyLinkedList<Politician> searchByParty(String party) {
        MyLinkedList<Politician> results = new MyLinkedList<>();

        for (int i = 0; i < politicians.size(); i++) {
            Politician p = politicians.get(i);
            if (p.getParty().equalsIgnoreCase(party)) {
                results.add(p);
            }
        }
        return results;
    }

    // Search by home county
    public MyLinkedList<Politician> searchByCounty(String county) {
        MyLinkedList<Politician> results = new MyLinkedList<>();

        for (int i = 0; i < politicians.size(); i++) {
            Politician p = politicians.get(i);
            if (p.getCounty().equalsIgnoreCase(county)) {
                results.add(p);
            }
        }
        return results;
    }

    @Override
    public String toString() {
        return politicians.toString();
    }
}
