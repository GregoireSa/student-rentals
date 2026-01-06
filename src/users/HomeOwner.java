package users;

public class HomeOwner extends User {
    
    public enum PaymentMethod {
        CARD,
        BANK_TRANSFER,
        PAYPAL
    }

    private PaymentMethod paymentMethod;
    private boolean identityVerified;

    public HomeOwner(String name, String email, String phone, PaymentMethod hpaymentMethod) {
        
        super(name, email, phone);
        paymentMethod = hpaymentMethod;
        identityVerified = false;
    }
   
    public PaymentMethod getpaymentMethod(){
        return paymentMethod;
    }
    public boolean isIndentityVerified(){
        return identityVerified;
    }

    public void setPaymentMethod(PaymentMethod newMethod){
        paymentMethod = newMethod;
    }
    public void verify(){
        identityVerified = true;
    }
    public void unverify(){
        identityVerified = false;
    }

}
