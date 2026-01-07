package storage;

import java.util.ArrayList;
import java.util.UUID;
import system.BookingRequest;

public class RequestStorage {
    
    private final ArrayList<BookingRequest> requests = new ArrayList<>();

    public BookingRequest findRequest(UUID requestId){
        
        for (BookingRequest r : requests){
            if (r.getRequestId().equals(requestId)){
                return r;
            }
        }
        return null;
    }

    public void addRequest(BookingRequest newRequest){
        requests.add(newRequest);
    }

    public ArrayList<BookingRequest> getRequests(){
        return requests;
    }
}
