package service;

import java.io.*;
import model.Complaint;
import util.FileUtil;
import util.IDGenerator;

public class ComplaintService {

    private static final String FILE = "./data/complaints.txt";

    public void addComplaint(int userId, String title, String description) {
        int id = IDGenerator.generateComplaintId();
        Complaint c = new Complaint(id, userId, title, description, "Pending");
        FileUtil.saveComplaint(c);
        System.out.println("Complaint Added with ID: " + id);
    }

    public void viewComplaints() {
        FileUtil.readComplaints();
    }

    public void viewUserComplaints(int userId) {
        // Try-with-resources ensures the file closes automatically
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] data = line.split(",");
                if (data.length > 1) {
                    int fileUserId = Integer.parseInt(data[1].trim());
                    if (fileUserId == userId) {
                        System.out.println(line);
                    }
                }
            }
        } catch (Exception e) {
            // This will tell you EXACTLY what went wrong (e.g., "File not found" or "Index 1 out of bounds")
            e.printStackTrace();
        }
    }

    public void searchComplaint(int complaintId) {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] data = line.split(",");
                if (data.length > 0) {
                    try {
                        int id = Integer.parseInt(data[0].trim());
                        if (id == complaintId) {
                            System.out.println("Complaint Found: " + line);
                            found = true;
                            break; // Exit loop once found
                        }
                    } catch (NumberFormatException e) {
                        continue; // Skip lines with non-numeric IDs (like headers)
                    }
                }
            }

            if (!found) {
                System.out.println("Complaint not found");
            }

        } catch (Exception e) {
            System.out.println("Error reading complaints file: " + e.getMessage());
        }
    }

    public void deleteComplaint(int complaintId) {
        File inputFile = new File(FILE);
        File tempFile = new File(inputFile.getParent(), "temp.txt");

        // Try-with-resources handles both reader and writer
        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile))) {

            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] data = line.split(",");
                try {
                    int id = Integer.parseInt(data[0].trim());
                    if (id != complaintId) {
                        bw.write(line);
                        bw.newLine();
                    }
                } catch (NumberFormatException e) {
                    // If it's a header or bad data, keep it in the file
                    bw.write(line);
                    bw.newLine();
                }
            }
        } catch (Exception e) {
            System.out.println("Error processing file: " + e.getMessage());
            return;
        }

        // Now that streams are closed, swap files
        if (inputFile.delete()) {
            tempFile.renameTo(inputFile);
            System.out.println("Complaint Deleted");
        } else {
            System.out.println("Could not delete original file. Check permissions.");
        }
    }

    public void updateStatus(int complaintId, String newStatus) {
        File inputFile = new File(FILE);
        File tempFile = new File(inputFile.getParent(), "temp.txt");

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile))) {

            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] data = line.split(",");
                try {
                    int id = Integer.parseInt(data[0].trim());
                    if (id == complaintId && data.length > 4) {
                        data[4] = newStatus;
                        line = String.join(",", data);
                    }
                } catch (NumberFormatException e) {
                    // Not an ID line, just write it as is
                }

                bw.write(line);
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error updating status: " + e.getMessage());
            return;
        }

        if (inputFile.delete()) {
            tempFile.renameTo(inputFile);
            System.out.println("Status Updated");
        }
    }
}