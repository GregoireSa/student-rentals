package system;

public class Address {
    
    private String streetName;
    private int houseNumber;
    private String postCode;

    public Address(String street, int number, String pCode){
        streetName = street;
        houseNumber = number;
        postCode = pCode;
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
    public String getAddress(){
        return houseNumber + " " + streetName + ", " + postCode; 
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

}
