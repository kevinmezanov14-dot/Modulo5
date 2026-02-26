package cl.hola.web.model;

import java.sql.Date;

public class Usuario {

    private int id;
    private String nick;
    private String email;
    private String password;
    private int edad;
    private Date fechaNacimiento;

    // 🔹 Constructor vacío (NECESARIO para DAO)
    public Usuario() {
    }

    // 🔹 Constructor para registro
    public Usuario(String nick, String email, String password, int edad, Date fechaNacimiento) {
        this.nick = nick;
        this.email = email;
        this.password = password;
        this.edad = edad;
        this.fechaNacimiento = fechaNacimiento;
    }

    // 🔹 Getters
    public int getId() {
        return id;
    }

    public String getNick() {
        return nick;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public int getEdad() {
        return edad;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    // 🔹 Setters (LO QUE FALTABA)
    public void setId(int id) {
        this.id = id;
    }

    public void setNick(String nick) {
        this.nick = nick;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
}