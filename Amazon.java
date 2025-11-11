package Fig1;

public class Amazon implements CloudHostingProvider, CDNProvider, CloudStorageProvider {

    @Override
    public void listServers() {
        System.out.println("Amazon: Listing AWS servers...");
    }

    @Override
    public String getServerRegion() {
        return "us-east-1";
    }

    @Override
    public String getCDNAddress() {
        return "cdn.aws.amazon.com";
    }

    @Override
    public void storeFile(String fileName) {
        System.out.println("Amazon: Storing file '" + fileName + "' in S3 bucket.");
    }

    @Override
    public String getFile(String fileName) {
        return "Amazon: Retrieved file '" + fileName + "' from S3.";
    }
}


