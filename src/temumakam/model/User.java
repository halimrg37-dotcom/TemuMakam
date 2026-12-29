/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package temumakam.model;

/**
 *
 * @author User
 */
public class User {
        private final int id;
    private final String nama;
    private final String username;

    public User (int id,String nama, String username) {
        this.id = id;
        this.nama = nama;
        this.username = username;
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getUsername() { return username; }
}
    

