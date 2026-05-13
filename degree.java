public class degree {
    private String degreeName;
    private String fieldOfStudy;
    private int durationInYears;

    public degree(String degreeName, String fieldOfStudy, int durationInYears) {
        this.degreeName = degreeName;
        this.fieldOfStudy = fieldOfStudy;
        this.durationInYears = durationInYears;
    }
    public degree() {
    }

    public void printDegreeInfo() {
        System.out.println("Degree Name: " + degreeName);
        System.out.println("Field of Study: " + fieldOfStudy);
        System.out.println("Duration (years): " + durationInYears);
    }
}