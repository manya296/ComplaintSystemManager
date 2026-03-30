package service;

import model.User;
import util.FileUtil;
import util.IDGenerator;

import java.io.BufferedReader;

public class UserService {

    // Register new user
    public int registerUser(String username, String password) {
        int id = IDGenerator.generateUserId();
        User user = new User(id, username, password);
        FileUtil.saveUser(user);
        System.out.println("User Registered Successfully. Your User ID: " + id);
        return id;
    }

    // Login existing user
    public int loginUser(String username, String password) {
        try {
            BufferedReader br = FileUtil.getUserReader();
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (data.length < 3) continue;

                int id = Integer.parseInt(data[0]);
                String fileUsername = data[1];
                String filePassword = data[2];

                if (fileUsername.equals(username) && filePassword.equals(password)) {
                    br.close();
                    System.out.println("Login Successful!");
                    return id;
                }
            }

            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Invalid Username or Password");
        return -1;
    }

    // View all users
    public void viewUsers() {
        try {
            BufferedReader br = FileUtil.getUserReader();
            String line;

            System.out.println("===== Users List =====");

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}