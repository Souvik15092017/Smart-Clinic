package model;

public class Doctor extends User{
    String specialisation;
    String availability;

    public Doctor()
    {
        super();
        this.specialisation="";
        this.availability="";
    }

    public Doctor(int id,String name,String email,String password,String specialisation,String availability)
    {
        super(id,name,email,password);
        this.specialisation=specialisation;
        this.availability=availability;
    }

    public String getRole()
    {
        return "Doctor";
    }

    public String getSpecialisation()
    {
        return this.specialisation;
    }

    public void setSpecialisation(String specialisation)
    {
        this.specialisation=specialisation;
    }

    public String getAvailability()
    {
        return this.availability;
    }

    public void setAvailability(String availibility)
    {
        this.availability=availibility;
    }
    
    @Override
    public String toString()
    {
        String flag=super.toString();
        return flag+ ", Specialisation= "+this.specialisation+", Availability= "+this.availability+"]";
    }


}
