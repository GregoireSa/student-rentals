package users;

public class HomeOwner extends User {
    
    public enum PaymentMethod {
        CARD,
        BANK_TRANSFER,
        PAYPAL
    }

    PaymentMethod paymentMethod;
    boolean identityVerified;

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
    public void updatePaymentMethod(PaymentMethod newMethod){
        paymentMethod = newMethod;
    }

}
