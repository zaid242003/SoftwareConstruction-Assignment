package Fig1;

public class Dropbox implements CloudStorageProvider {

    @Override
    public void storeFile(String fileName) {
        System.out.println("Dropbox: Storing file '" + fileName + "' in Dropbox storage.");
    }

    @Override
    public String getFile(String fileName) {
        return "Dropbox: Retrieved file '" + fileName + "'.";
    }
}

