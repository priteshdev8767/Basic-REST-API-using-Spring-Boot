package net.java.myJava.bean;

public class Students {
    private String fname;
    private int id;
    private String lname;
    private int duration;
    private String domain;
    private int stipned;

    public Students(String fname, int stipned, String domain, int duration, String lname, int id) {
        this.fname = fname;
        this.stipned = stipned;
        this.domain = domain;
        this.duration = duration;
        this.lname = lname;
        this.id = id;
    }

    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public int getStipned() {
        return stipned;
    }

    public void setStipned(int stipned) {
        this.stipned = stipned;
    }

    public String getDomain() {
        return domain;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getLname() {
        return lname;
    }

    public void setLname(String lname) {
        this.lname = lname;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
