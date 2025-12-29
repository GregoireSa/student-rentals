package system;
import java.time.LocalDate;

public class DateRange {
    
    LocalDate startDate;
    LocalDate endDate;

    public DateRange(LocalDate start, LocalDate end){
        if (start == null || end == null){
            throw new IllegalArgumentException("Dates cannot be null.");
        }
        if (end.isBefore(start)){
            throw new IllegalArgumentException("End date must be after the start date.");
        }

        this.startDate = start;
        this.endDate = end;
    }

    public LocalDate getStart(){
        return startDate;
    }

    public LocalDate getEnd(){
        return endDate;
    }

}