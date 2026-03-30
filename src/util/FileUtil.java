package util;

import java.io.*;
import model.Complaint;
import model.User;

public class FileUtil {

    private static final String COMPLAINT_FILE = "data/complaints.txt";
    private static final String USER_FILE = "data/users.txt";

    public static void saveComplaint(Complaint c) {
        try {
            BufferedWriter bw = new BufferedWriter(
                    new FileWriter(COMPLAINT_FILE, true));
            bw.write(c.toString());
            bw.newLine();
            bw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void readComplaints() {
        try {
            BufferedReader br = new BufferedReader(
                    new FileReader(COMPLAINT_FILE));
            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static BufferedReader getComplaintReader() throws Exception {
        return new BufferedReader(new FileReader(COMPLAINT_FILE));
    }

    public static void saveUser(User u) {
        try {
            BufferedWriter bw = new BufferedWriter(
                    new FileWriter(USER_FILE, true));
            bw.write(u.toString());
            bw.newLine();
            bw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static BufferedReader getUserReader() throws Exception {
        return new BufferedReader(new FileReader(USER_FILE));
    }
}