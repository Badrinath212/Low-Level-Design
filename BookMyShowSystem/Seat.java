package BookMyShowSystem;

import java.time.LocalDateTime;

public class Seat {
    private String seatId;
    private int seatNo;
    private SeatType seatType;
    private Character rowCharacter;
    private BookingStatus bookingStatus;
    private LocalDateTime lockExpiresAt;

    public Seat(String seatId, int seatNo, SeatType seatType, Character rowCharacter, BookingStatus bookingStatus) {
        this.seatId = seatId;
        this.seatNo = seatNo;
        this.seatType = seatType;
        this.rowCharacter = rowCharacter;
        this.bookingStatus = bookingStatus;
    }

    public String getSeatID() {
        return seatId;
    }

    public void setTtl() {
       lockExpiresAt = LocalDateTime.now().plusSeconds(600);
    }

    public synchronized void clearTtl() {
        lockExpiresAt = null;
    }

    public SeatType getSeatType() {
        return seatType;
    }

    public int getSeatNo() {
        return seatNo;
    }

    public Character getRowCharacter() {
        return rowCharacter;
    }

    public synchronized BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public synchronized void setBookingStatus(BookingStatus status) {
        bookingStatus = status;
        if (status != BookingStatus.PENDING) {
            clearTtl();
        }
    }

    public synchronized boolean isExpired() {
        return bookingStatus == BookingStatus.PENDING
                && lockExpiresAt != null
                && LocalDateTime.now().isAfter(lockExpiresAt);
    }
}
