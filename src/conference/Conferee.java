package conference;

import java.io.Serializable;

public class Conferee implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private String familyName;
    private String placeOfWork;
    private String reportTitle;
    private String email;

    public Conferee(String name, String familyName, String placeOfWork, String reportTitle, String email) {
        this.name = name;
        this.familyName = familyName;
        this.placeOfWork = placeOfWork;
        this.reportTitle = reportTitle;
        this.email = email;
    }

    // Геттери (необхідні для формування XML на сервері)
    public String getName() { return name; }
    public String getFamilyName() { return familyName; }
    public String getPlaceOfWork() { return placeOfWork; }
    public String getReportTitle() { return reportTitle; }
    public String getEmail() { return email; }
}
