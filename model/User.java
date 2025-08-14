package model;

public abstract class User {
    private int id;
    private String name;
    private String email;
    private String password;

    public abstract String getRole();

    public User(){
        this.id=0;
        this.name="";
        this.email="";
        this.password="";
    }
    public User(int id,String name,String email,String password)
    {
        this.id=id;
        this.name=name;
        this.email=email;
        this.password=password;
    }

    public int getId(){
        return this.id;
    }

    public void setId(int id)
    {
        this.id=id;
    }

    public String getName()
    {
        return this.name;
    }

    public void setName(String name)
    {
        this.name=name;
    }

    public String getEmail()
    {
        return this.email;
    }

    public void setEmail(String email)
    {
        this.email=email;
    }

    public String getPassword()
    {
        return this.password;
    }

    public void setPassword(String password)
    {
        this.password=password;
    }

    @Override
    public String toString()
    {
        return "User [ID=" + id + ", Name=" + name + ", Email=" + email ;

    }

}
