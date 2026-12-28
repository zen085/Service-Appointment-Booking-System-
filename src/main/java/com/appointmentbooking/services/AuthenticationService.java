package  com.appointmentbooking.services;

import java.sql.SQLException;
import java.util.Optional;

import com.appointmentbooking.dao.UserDAO;
import com.appointmentbooking.models.User;
import com.appointmentbooking.security.PasswordUtil;


public class AuthenticationService{

    private final UserDAO userDAO;

    public AuthenticationService(){
        this.userDAO = new UserDAO();
    }

    // register a customer
    public User registerCustomer(
        String fullname,
        String email,
        String password,
        String phone
    ) throws SQLException{

        // validate required fields
        if(fullname == null || fullname.isBlank()){
            throw new IllegalArgumentException(
                "Full name is required."
            );
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email is required.");
        }

        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters."
            );
        }

        // normalize email
        email = email.trim().toLowerCase();

        // check for duplicate emails
        if(userDAO.emailExists(email)){
            throw  new IllegalArgumentException(
                "An account with this email already exists."
            );
        }

        // hash password
        String passwordHash = PasswordUtil.hashPassword(password);

        // create customer object
        User user = new User();

        user.setFullname(fullname);
        user.setEmail(email);
        user.setPasswordHash(passwordHash);
        user.setPhone(phone);
        user.setRole("CUSTOMER");
        user.setBusinessName(null);

        try {
            return userDAO.createUser(user);

        }catch (SQLException e) {

            // PostgreSQL error code 23505 means unique constraint violation.
            if ("23505".equals(e.getSQLState())) {
                throw new IllegalArgumentException(
                        "An account with this email already exists."
                );
            }

            throw e;
        }

    }

    // authencticate existing user
    public Optional<User> login(String email, String password)
      throws SQLException{

        if(email == null || email.isBlank() || 
            password == null || password.isEmpty()
        ){
            return Optional.empty();
        }

        email = email.trim().toLowerCase();
        User user = userDAO.findByEmail(email);

        if(user == null){
            return Optional.empty();
        }

        boolean passwordCorrect = PasswordUtil.checkPassword(
            password, user.getPasswordHash()
        );

        if(!passwordCorrect){
            return Optional.empty();
        }

        return Optional.of(user);
    }
      

    

}
