package system;

public class Address {
    
    String streetName;
    int houseNumber;
    String postCode;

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
}
