package Entity;

public class Customer {
    private int id;;
    private String name;
    private int age;
    private int creditscore;
    private double annualIncome;
    private String city;
    private double eligibleloanamount;
    
    public Customer(int id, String name, int age, int creditscore, double annualIncome,String city, double eligibleloanamount) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.creditscore = creditscore;
        this.annualIncome=annualIncome;
        this.city = city;
        this.eligibleloanamount = eligibleloanamount;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public int getCreditscore() {
        return creditscore;
    }
    public void setCreditscore(int creditscore) {
        this.creditscore = creditscore;
    }
    
    public double getAnnualIncome() {
        return annualIncome;
    }
    public void setAnnualIncome(double annualIncome) {
        this.annualIncome = annualIncome;
    }
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public double getEligibleloanamount() {
        return eligibleloanamount;
    }
    public void setEligibleloanamount(double eligibleloanamount) {
        this.eligibleloanamount = eligibleloanamount;
    }
    
}
