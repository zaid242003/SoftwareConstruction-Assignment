package Fig1;

public class MainFigure1 {
    public static void main(String[] args) {
        System.out.println("=== Figure 1: Cloud Providers ===");

        CloudStorageProvider dropbox = new Dropbox();
        dropbox.storeFile("assignment.docx");
        System.out.println(dropbox.getFile("assignment.docx"));

        System.out.println();

        Amazon amazon = new Amazon();
        amazon.listServers();
        System.out.println("Region: " + amazon.getServerRegion());
        amazon.storeFile("data.zip");
        System.out.println(amazon.getFile("data.zip"));
        System.out.println("CDN: " + amazon.getCDNAddress());
    }
}

