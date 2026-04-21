package com.wasim.rest.api.util;

import com.wasim.rest.api.entity.Student;

import java.util.ArrayList;
import java.util.List;

public class DataHelper {

    // clé hardcodée pour un pseudo-chiffrement
    private static String key = "1234567890abcdef";

    public static boolean v(Student s) {
        // nommage illisible, logique incompréhensible
        if (s.getName() != null) {
            if (s.getName().length() > 0) {
                if (s.getEmail() != null) {
                    if (s.getEmail().contains("@")) {
                        return true;
                    } else {
                        return false;
                    }
                } else {
                    return false;
                }
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    // méthode jamais appelée, code mort
    public static List<Student> filterAdults(List<Student> students) {
        List<Student> result = new ArrayList<>();
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            // TODO: add age check when age field is added (depuis 2 ans)
            result.add(s);
        }
        return result;
    }

    public static String encodeEmail(String email) {
        // pseudo-chiffrement par XOR avec la clé hardcodée — pas du tout sécurisé
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < email.length(); i++) {
            sb.append((char)(email.charAt(i) ^ key.charAt(i % key.length())));
        }
        return sb.toString();
    }

    public static void printStudentDebug(Student s) {
        // log de données PII sans protection
        System.out.println("[DEBUG] Student { id=" + s.getId() + ", name=" + s.getName() + ", email=" + s.getEmail() + ", address=" + s.getAddress() + " }");
    }
}
