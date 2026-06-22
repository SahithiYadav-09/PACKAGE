/*package com.drdl.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins="http://localhost:5173")
public class StudentController {

    @Autowired
    private DataSource dataSource;

    @PostMapping("/register")
    @SuppressWarnings("CallToPrintStackTrace")
    public String registerStudent(@RequestBody StudentRequest req) {
        String sql = "INSERT INTO STUDENTS (USER_ID, NAME, PASSWORD, FAVORITE_COLOR, NICKNAME,LAST_PASSWORD_CHANGE,PASSWORD_EXPIRY) VALUES (?, ?, ?, ?, ?,?,?)";

        // Use try-with-resources to close both Connection and PreparedStatement
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, req.getUserId());
            ps.setString(2, req.getName());
            ps.setString(3, req.getPassword());
            ps.setString(4, req.getFavoriteColor());
            ps.setString(5, req.getNickname());
            ps.setTimestamp(6,new java.sql.Timestamp(System.currentTimeMillis()) );
            ps.setTimestamp(7,new java.sql.Timestamp(System.currentTimeMillis()+5*60*1000));
            int rows = ps.executeUpdate();
            return rows + " Student Registered Successfully";

        } catch (SQLException e) {
            e.printStackTrace();
            return "ERROR: " + e.getMessage();
        }
    }
    /* 
    @PostMapping("/login")
@CrossOrigin(origins = "http://localhost:5173") // allow React frontend
    @SuppressWarnings("CallToPrintStackTrace")
public String loginStudent(@RequestBody StudentRequest req) {
    String sql = "SELECT password FROM STUDENTS WHERE user_id = ?";

    try (Connection con = dataSource.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, req.getUserId()); // bind userId
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            String dbPwd = rs.getString("password"); // column in Oracle
            if (dbPwd.equals(req.getPassword())) {
                return "Login Successful ✅";
            } else {
                return "Invalid Password ❌";
            }
        } else {
            return "User ID not found ❌";
        }

    } catch (SQLException e) {
        e.printStackTrace();
        return "ERROR: " + e.getMessage();
    }
}
}*/
/*  @GetMapping("/students")
public List<Map<String, Object>> getAllStudents() {

    List<Map<String, Object>> list = new ArrayList<>();

    try (
        Connection con = dataSource.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "SELECT user_id, name, favorite_color, nickname FROM students"
        );
        ResultSet rs = ps.executeQuery()
    ) {

        while (rs.next()) {
            Map<String, Object> row = new HashMap<>();
            row.put("userId", rs.getString("user_id"));
            row.put("name", rs.getString("name"));
            row.put("favoriteColor", rs.getString("favorite_color"));
            row.put("nickname", rs.getString("nickname"));
            list.add(row);
        }

    } catch (Exception e) {
    }

    return list;
}
}
*/

package com.drdl.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;




@RestController


@CrossOrigin(origins="http://localhost:5173")




public class StudentController {





    @Autowired
    private DataSource dataSource;

    @PostMapping("/register")
    @SuppressWarnings("CallToPrintStackTrace")
    public String registerStudent(@RequestBody StudentRequest req) {
        String sql = "INSERT INTO STUDENTS (USER_ID, NAME,DOB,PASSWORD, FAVORITE_COLOR, NICKNAME,PET_NAME, LAST_PASSWORD_CHANGE, PASSWORD_EXPIRY) VALUES (?, ?,?, ?,?, ?, ?, ?,?)";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

          ps.setString(1, req.getUserId());
ps.setString(2, req.getName());

// DOB (yyyy-mm-dd)
if (req.getDob() != null && !req.getDob().trim().isEmpty()) {
    ps.setDate(3, java.sql.Date.valueOf(req.getDob()));
} else {
    ps.setNull(3, java.sql.Types.DATE);
}

ps.setString(4, req.getPassword());
ps.setString(5, req.getFavoriteColor());
ps.setString(6, req.getNickname());
ps.setString(7, req.getPetName());

ps.setTimestamp(8, new java.sql.Timestamp(System.currentTimeMillis()));
ps.setTimestamp(9, new java.sql.Timestamp(System.currentTimeMillis() + 5 * 60 * 1000));


            int rows = ps.executeUpdate();
            return rows + " Student Registered Successfully";

        } catch (SQLException e) {
            e.printStackTrace();
            return "ERROR: " + e.getMessage();
        }
    }

    @GetMapping("/students")
    @SuppressWarnings("CallToPrintStackTrace")
    public List<Map<String, Object>> getAllStudents() {
        List<Map<String, Object>> list = new ArrayList<>();

        String sql = "SELECT user_id, name, favorite_color, nickname FROM STUDENTS";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                row.put("userId", rs.getString("user_id"));
                row.put("name", rs.getString("name"));
                row.put("favoriteColor", rs.getString("favorite_color"));
                row.put("nickname", rs.getString("nickname"));
                list.add(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    /*@PostMapping("/login")
@CrossOrigin(origins = "http://localhost:5173")
public String loginStudent(@RequestBody StudentRequest req) {
    String sql = "SELECT PASSWORD FROM STUDENTS WHERE USER_ID = ?";
    try (Connection con = dataSource.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, req.getUserId());
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            String dbPwd = rs.getString("PASSWORD");
            if (dbPwd.equals(req.getPassword())) {
                return "Login Successful ✅";
            } else {
                return "Invalid Password ❌";
            }
        } else {
            return "User ID not found ❌";
        }
    } catch (Exception e) {
        e.printStackTrace();
        return "ERROR: " + e.getMessage();
    }
}*/
@PostMapping("/login")
@CrossOrigin(origins = "http://localhost:5173")
    @SuppressWarnings("CallToPrintStackTrace")
public String loginStudent(@RequestBody StudentRequest req) {
    String sql = "SELECT PASSWORD FROM STUDENTS WHERE USER_ID = ?";
    try (Connection con = dataSource.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, req.getUserId());
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            String dbPwd = rs.getString("PASSWORD");
            if (dbPwd != null && dbPwd.equals(req.getPassword())) {
                return "Login Successful ✅";
            } else {
                return "Invalid Password ❌";
            }
        } else {
            return "User ID not found ❌";
        }
    } catch (Exception e) {
        e.printStackTrace();
        return "ERROR: " + e.getMessage();
    }
}

/*@PostMapping("/change-password")
    @SuppressWarnings("CallToPrintStackTrace")
public String changePassword(@RequestBody StudentRequest req) {

    String checkSql =
        "SELECT PASSWORD FROM STUDENTS WHERE USER_ID = ?";

    String updateSql =
        "UPDATE STUDENTS SET PASSWORD = ? WHERE USER_ID = ?";

    try (Connection con = dataSource.getConnection()) {

        // 1️⃣ Check old password
        PreparedStatement checkPs = con.prepareStatement(checkSql);
        checkPs.setString(1, req.getUserId());
        ResultSet rs = checkPs.executeQuery();

        if (!rs.next()) {
            return "User ID not found ❌";
        }

        String dbPwd = rs.getString("PASSWORD");

        if (!dbPwd.equals(req.getOldPassword())) {
            return "Old password incorrect ❌";
        }

        // 2️⃣ Update password
        PreparedStatement updatePs = con.prepareStatement(updateSql);
        updatePs.setString(1, req.getNewPassword());
        updatePs.setString(2, req.getUserId());

        updatePs.executeUpdate();
        return "Password changed successfully ✅";

    } catch (Exception e) {
        e.printStackTrace();
        return "Error: " + e.getMessage();
    }
}




}*/
@PostMapping("/change-password")
@CrossOrigin(origins = "http://localhost:5173")
    @SuppressWarnings("CallToPrintStackTrace")
public String changePassword(@RequestBody ChangePasswordRequest req) {

    String selectSql =
        "SELECT TRIM(PASSWORD) FROM STUDENTS WHERE USER_ID = ?";

    String updateSql =
        "UPDATE STUDENTS SET PASSWORD = ? WHERE USER_ID = ?";

    try (Connection con = dataSource.getConnection();
         PreparedStatement ps = con.prepareStatement(selectSql)) {

        ps.setString(1, req.getUserId());
        ResultSet rs = ps.executeQuery();

        if (!rs.next()) {
            return "User not found ❌";
        }

        String dbPassword = rs.getString(1);

        // 🔥 THIS WAS YOUR PROBLEM
        if (!dbPassword.equals(req.getOldPassword().trim())) {
            return "Old password incorrect ❌";
        }

        try (PreparedStatement ups = con.prepareStatement(updateSql)) {
            ups.setString(1, req.getNewPassword().trim());
            ups.setString(2, req.getUserId());
            ups.executeUpdate();
        }

        return "Password changed successfully ✅";

    } catch (SQLException e) {
        e.printStackTrace();
        return "ERROR: " + e.getMessage();
    }
}


@PostMapping("/forgot-password")
@CrossOrigin(origins = "http://localhost:5173")
@SuppressWarnings({"CallToPrintStackTrace", "CallToPrintStackTrace"})
    public String forgotPassword(@RequestBody ForgotPasswordRequest req) {
        String sql = "SELECT PASSWORD FROM STUDENTS WHERE USER_ID=? AND PET_NAME=? AND FAVORITE_COLOR=? AND NICKNAME=?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, req.getUserId());
            ps.setString(2, req.getPetName());
            ps.setString(3, req.getFavoriteColor());
            ps.setString(4, req.getFriendName());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return "Your password is: " + rs.getString("PASSWORD");
            } else {
                return "Security answers do not match ❌";
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return "ERROR: " + e.getMessage();
        }
    }

}
