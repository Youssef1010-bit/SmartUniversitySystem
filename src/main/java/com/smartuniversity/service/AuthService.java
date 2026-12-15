package com.smartuniversity.service;

   import com.smartuniversity.dao.UserDao;
    import com.smartuniversity.model.User;
   import org.mindrot.jbcrypt.BCrypt;

    public class AuthService {

        private UserDao userDao;

        public AuthService(UserDao userDao) {
            this.userDao = userDao;
        }

        public User login(String username, String password) {

            if (username == null || username.isBlank()) {
                return null;
            }

            if (password == null || password.isBlank()) {
                return null;
            }

            User user = userDao.findByUsername(username);

            if (user == null) {
                return null;
            }

            if (!BCrypt.checkpw(password, user.getPasswordHash())) {
                return null;
            }

            return user;
        }

}
