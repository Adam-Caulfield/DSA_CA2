package Controller;

import Models.*;
import DataStructures.MyLinkedList;

import java.io.*;
import java.util.Scanner;

public class SystemAPI {

    private PoliticianAPI politicianAPI = new PoliticianAPI();
    private ElectionAPI electionAPI = new ElectionAPI();

    // ---------------------------
    // GETTERS
    // ---------------------------
    public PoliticianAPI getPoliticianAPI() {
        return politicianAPI;
    }

    public ElectionAPI getElectionAPI() {
        return electionAPI;
    }

    // ---------------------------
    // ADD METHODS
    // ---------------------------
    public void addPolitician(Politician p) {
        politicianAPI.addPolitician(p);
    }

    public void addElection(Election e) {
        electionAPI.addElection(e);
    }

    public void addCandidateToElection(ElectionType type, int year, Candidate c) {
        electionAPI.addCandidateToElection(type, year, c);
    }

    // ---------------------------
    // LIST METHODS
    // ---------------------------
    public MyLinkedList<Politician> listPoliticians() {
        return politicianAPI.getAllPoliticians();
    }

    public MyLinkedList<Election> listElections() {
        return electionAPI.getAllElections();
    }

    // ---------------------------
    // DELETE METHODS
    // ---------------------------
    public boolean deletePolitician(String name) {
        return politicianAPI.deletePolitician(name);
    }

    public boolean deleteElection(ElectionType type, int year) {
        return electionAPI.deleteElection(type, year);
    }

    // ---------------------------
    // UPDATE METHODS
    // ---------------------------
    public boolean updatePoliticianParty(String name, String newParty) {
        return politicianAPI.updateParty(name, newParty);
    }

    public boolean updatePoliticianCounty(String name, String newCounty) {
        return politicianAPI.updateCounty(name, newCounty);
    }

    public boolean updateElectionLocation(ElectionType type, int year, String newLocation) {
        return electionAPI.updateLocation(type, year, newLocation);
    }

    public boolean updateElectionSeats(ElectionType type, int year, int newSeats) {
        return electionAPI.updateSeats(type, year, newSeats);
    }

    // ---------------------------
    // SEARCH METHODS — Politicians
    // ---------------------------
    public MyLinkedList<Politician> searchPoliticiansByName(String partialName) {
        return politicianAPI.searchByPartialName(partialName);
    }

    public MyLinkedList<Politician> searchPoliticiansByParty(String party) {
        return politicianAPI.searchByParty(party);
    }

    public MyLinkedList<Politician> searchPoliticiansByCounty(String county) {
        return politicianAPI.searchByCounty(county);
    }

    // ---------------------------
    // SEARCH METHODS — Elections
    // ---------------------------
    public MyLinkedList<Election> searchElectionsByType(ElectionType type) {
        return electionAPI.searchByType(type);
    }

    public MyLinkedList<Election> searchElectionsByYear(int year) {
        return electionAPI.searchByYear(year);
    }

    public MyLinkedList<Election> searchElectionsByTypeAndYear(ElectionType type, int year) {
        return electionAPI.searchByTypeAndYear(type, year);
    }

    public MyLinkedList<Election> searchElectionsByLocation(String location) {
        return electionAPI.searchByLocation(location);
    }

    public MyLinkedList<Election> searchElectionsByYearRange(int start, int end) {
        return electionAPI.searchByYearRange(start, end);
    }


    // ================================================================
    //            SAVE & LOAD  (NEW — FULL FEATURE)
    // ================================================================

    // ---------------------------
    // SAVE ALL DATA
    // ---------------------------
    public void saveToFile(String filename) {
        try (PrintWriter out = new PrintWriter(new FileWriter(filename))) {

            // -------- POLITICIANS --------
            out.println("[POLITICIANS]");
            for (Politician p : listPoliticians()) {
                out.println(
                        p.getName() + ";" +
                                p.getDob() + ";" +
                                p.getParty() + ";" +
                                p.getCounty() + ";" +
                                p.getImageURL()
                );
            }

            // -------- ELECTIONS --------
            out.println("[ELECTIONS]");
            for (Election e : listElections()) {
                out.println(
                        e.getType() + ";" +
                                e.getLocation() + ";" +
                                e.getYear() + ";" +
                                e.getSeats()
                );

                for (Candidate c : e.getCandidates()) {
                    out.println("CANDIDATE;" +
                            c.getPolitician().getName() + ";" +
                            c.getPartyAtElection() + ";" +
                            c.getVotes());
                }

                out.println("END");
            }

            System.out.println("Data saved.");

        } catch (Exception e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }


    // ---------------------------
    // LOAD ALL DATA
    // ---------------------------
    public void loadFromFile(String filename) {
        try {
            File file = new File(filename);
            if (!file.exists()) {
                System.out.println("No saved file found.");
                return;
            }

            Scanner sc = new Scanner(file);
            boolean readingPol = false;
            boolean readingElections = false;

            Election currentElection = null;

            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();

                if (line.equals("[POLITICIANS]")) {
                    readingPol = true;
                    readingElections = false;
                    continue;
                }
                if (line.equals("[ELECTIONS]")) {
                    readingPol = false;
                    readingElections = true;
                    continue;
                }

                // Load politicians
                if (readingPol && !line.isEmpty()) {
                    String[] p = line.split(";");
                    Politician pol = new Politician(p[0], p[1], p[2], p[3], p[4]);
                    addPolitician(pol);
                }

                // Load elections
                else if (readingElections && !line.isEmpty()) {

                    if (line.startsWith("CANDIDATE")) {
                        String[] c = line.split(";");
                        Politician pol = politicianAPI.findByName(c[1]);
                        Candidate cand = new Candidate(pol, c[2], Integer.parseInt(c[3]));
                        currentElection.addCandidate(cand);
                    }

                    else if (line.equals("END")) {
                        currentElection = null;
                    }

                    else {
                        String[] e = line.split(";");
                        currentElection = new Election(
                                ElectionType.valueOf(e[0]),
                                e[1],
                                Integer.parseInt(e[2]),
                                Integer.parseInt(e[3])
                        );
                        addElection(currentElection);
                    }
                }
            }

            sc.close();
            System.out.println("Data loaded.");

        } catch (Exception e) {
            System.out.println("Error loading: " + e.getMessage());
        }
    }
}
