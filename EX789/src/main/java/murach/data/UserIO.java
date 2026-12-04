package murach.data;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import murach.business.User;

public class UserIO {

    private static User parseUser(String line) {
        if (line == null || line.trim().isEmpty()) {
            return null;
        }
        String[] parts = line.split("\\|", -1);
        if (parts.length < 3) {
            return null;
        }
        String email = parts[0].trim();
        String firstName = parts[1].trim();
        String lastName = parts[2].trim();
        String address = parts.length > 3 ? parts[3].trim() : "";
        String wantUpdates = parts.length > 4 && !parts[4].trim().isEmpty() ? parts[4].trim() : "Yes";
        return new User(firstName, lastName, email, address, wantUpdates);
    }

    private static String formatUser(User user) {
        String safeAddress = user.getAddress() != null ? user.getAddress().replace("|", " ") : "";
        String safeUpdates = user.getWantUpdates() != null ? user.getWantUpdates() : "No";
        return user.getEmail() + "|"
                + user.getFirstName() + "|"
                + user.getLastName() + "|"
                + safeAddress + "|"
                + safeUpdates;
    }

    public static synchronized void saveOrUpdate(User user, String filepath) throws IOException {
        ArrayList<User> users = getUsers(filepath);
        boolean updated = false;
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getEmail().equalsIgnoreCase(user.getEmail())) {
                users.set(i, user);
                updated = true;
                break;
            }
        }
        if (!updated) {
            users.add(user);
        }

        File file = new File(filepath);
        try (PrintWriter out = new PrintWriter(new FileWriter(file, false))) {
            for (User u : users) {
                out.println(formatUser(u));
            }
        }
    }

    public static User getUser(String email, String filepath) throws IOException {
        if (email == null || email.trim().isEmpty()) {
            return null;
        }
        for (User u : getUsers(filepath)) {
            if (email.equalsIgnoreCase(u.getEmail())) {
                return u;
            }
        }
        return null;
    }

    public static ArrayList<User> getUsers(String filepath) throws IOException {
        ArrayList<User> users = new ArrayList<User>();
        File file = new File(filepath);
        if (!file.exists()) {
            return users;
        }
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String line = in.readLine();
            while (line != null) {
                User user = parseUser(line);
                if (user != null) {
                    users.add(user);
                }
                line = in.readLine();
            }
        }
        return users;
    }
}
