package com.drdl.controller;

import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins="http://localhost:5174")
public class StudentRequest {

    private String userId;
    private String name;
    private String password;
    private String favoriteColor;
    private String nickname;

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

      /*private String dob;
public String getDob() { return dob; }
public void setDob(String dob) { this.dob = dob; }*/
private String dob;

public String getDob() {
    return dob;
}

public void setDob(String dob) {
    this.dob = dob;
}


    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    private String petName;

public String getPetName() {
    return petName;
}

public void setPetName(String petName) {
    this.petName = petName;
}


    public String getFavoriteColor() { return favoriteColor; }
    public void setFavoriteColor(String favoriteColor) { this.favoriteColor = favoriteColor; }

    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }


   

}
    