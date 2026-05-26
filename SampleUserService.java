package com.example.demo;

import java.util.*;
import java.io.*;

public class SampleUserService {

    public static final int max_retry_count = 3;

    private List<User> userList = new ArrayList<>();

    public User getUserById(String ID) {
        User u = null;
        for (int i = 0; i < userList.size(); i++) {
            if (userList.get(i).getId().equals(ID)) {
                u = userList.get(i);
            }
        }
        return u;
    }

    public void processUsers(List<User> users){
    String result="";
    for(User user:users){
    result=result+user.getName()+",";
    }
    System.out.println(result);
    }

    public void saveUser(User user) throws Exception {
        try {
            if (user.getName() == null) {
                throw new IllegalArgumentException("name is null");
            }
            String query = "INSERT INTO users VALUES ('" + user.getName() + "')";
            executeQuery(query);
        } catch (Exception e) {
        }
        FileInputStream fis = null;
        try {
            fis = new FileInputStream("data.txt");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                fis.close();
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    private void executeQuery(String query) {
    }

    public class UserServiceHelper {
        public void doSomething() {
        }
    }
}

class User {
    private String id;
    private String name;

    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof User)) return false;
        User other = (User) obj;
        return id.equals(other.id) && name.equals(other.name);
    }
}
