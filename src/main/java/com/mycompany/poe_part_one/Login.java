 /*PROG5121
*REFERENCES:
*Java Programming Tenth edition by joyce farrell  for loop
*w3school for checkmethods
*Junit,"Junit documentation",junit.org,2024.Available:https//junit.org/junit4/.
*oracle "Class creation" docs.oracle.com,2024.Available:https://docsoracle.com/javase/8/docs/api/java/util/regex/pattern.html
*/


package com.mycompany.poe_part_one;
import java.util.regex.Pattern;
import java.util.regex.Matcher;


public class Login {
    //variables
     
    private String username;
    private String password;
    private String SAcellnumber;
    
    
    //constructors
    public Login(String username,String password,String SAcellnumber){
       this.username = username;
       this.password = password;
       this.SAcellnumber = SAcellnumber;
    }
    
    
    public Login(String SAcellnumber){
        this.SAcellnumber = SAcellnumber;
    }

    public Login() {
        
    }
   
    public boolean checkSAcellnumber( String cellnumber){
        String SAcellnumberPattern = "^\\+27\\d{9}$";
        Pattern regexPattern = Pattern.compile(SAcellnumberPattern);
        Matcher match = regexPattern.matcher(cellnumber);
        return match.matches();
    }
    public boolean checkUsername(String username){
        return username.contains("_");
        
       
    }
    public boolean checkPassword(String password){
       return password.matches("^(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?]).{8,}$"); 
       
		    
    }
     public String registerUser(String username,String password,String cellnumber){
        if (!checkUsername(username)){
            return "username is not correct";
        }
        if (!checkPassword(password)){
            return "password is not correct";
            
        }
        if (!checkSAcellnumber(cellnumber)){
            return "cell number is not correct";
        }
        this.username = username;
        this.password = password;
        this.SAcellnumber = cellnumber;
        return "User has been registered successfully";
     }//end of registerUser method
     public boolean LoginUser(String username,String password){
        return this.username.equals(username)&& this.password.equals(password);
    }
    
     public String returnLoginStatus(String username,String password){
         if (LoginUser(username,password)){
             return " welcome " + username;
         }
         else{
             return " username or password incorrect";
         }
     }
     
     
         
    
    
        
    
    
    
}//end of main class


