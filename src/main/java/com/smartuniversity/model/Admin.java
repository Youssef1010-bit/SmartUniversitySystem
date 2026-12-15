package com.smartuniversity.model;

    public class Admin extends User {

        public Admin(int userId, String username, String passwordHash,
                     String fullName, String email) {

            super(userId, username, passwordHash, fullName, email, "ADMIN");
        }

}
