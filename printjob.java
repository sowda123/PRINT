package queue;

public class printjob {
    private String jobId;
    private String studentName;
    private String documentName;
    private int pages;

    public printjob(String jobId, String studentName, String documentName, int pages) {
        this.jobId = jobId;
        this.studentName = studentName;
        this.documentName = documentName;
        this.pages = pages;
    }

    public String getJobId() {
        return jobId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDocumentName() {
        return documentName;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public String toString() {
        return jobId + " | " + studentName + " | "
                + documentName + " | " + pages;


    }
}


