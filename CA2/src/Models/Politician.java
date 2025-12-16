package Models;

public class Politician {

    private String name;
    private String dob;
    private String party;
    private String county;
    private String imageUrl;

    public Politician(String name, String dob, String party, String county, String imageUrl) {
        this.name = name;
        this.dob = dob;
        this.party = party;
        this.county = county;
        this.imageUrl = imageUrl;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getParty() {
        return party;
    }

    public void setParty(String party) {
        this.party = party;
    }

    public String getCounty() {
        return county;
    }

    public void setCounty(String county) {
        this.county = county;
    }

    public String getImageURL() {
        return imageUrl;
    }

    public void setImageURL(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    @Override
    public String toString() {
        return "Politician{" +
                "name='" + name + '\'' +
                ", dob='" + dob + '\'' +
                ", party='" + party + '\'' +
                ", county='" + county + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                '}';
    }
}
