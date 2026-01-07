package system;

public class Address {
    
    private String streetName;
    private int houseNumber;
    private String postCode;
    private String city;

    public Address(String street, int number, String pCode, String cityName){
        streetName = street;
        houseNumber = number;
        postCode = pCode;
        city = cityName;
    }

    public String getStreetName(){
        return streetName;
    }
    public int getHouseNumber(){
        return houseNumber;
    }
    public String getPostCode(){
        return postCode;
    }
    public String getCity(){
        return city;
    }
    @Override
    public String toString(){
        return houseNumber + " " + streetName + " - " + city + " " + postCode; 
    }

    public void setStreetName(String newStreetName){
        streetName = newStreetName;
    }
    public void setHouseNumber(int newHouseNumber){
        houseNumber = newHouseNumber;
    }
    public void setPostCode(String newPostCode){
        postCode = newPostCode;
    }
    public void setCity(String newCity){
        city = newCity;
    }

}
