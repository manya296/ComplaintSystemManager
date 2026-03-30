package util;

public class IDGenerator {
    private static int currentuserId = 1000;
    private static int currentcomplaintId = 1000;


    public static int generateUserId() {
        return currentuserId++;
    }
    public static int generateComplaintId() {
        return currentcomplaintId++;
    }

}