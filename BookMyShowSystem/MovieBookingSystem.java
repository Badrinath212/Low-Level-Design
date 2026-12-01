package BookMyShowSystem;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class MovieBookingSystem {
    private List<Theater> theaters;
    private List<Movie> runningMovies;

    public MovieBookingSystem(List<Theater> theaters, List<Movie> runningMovies) {
        this.theaters = theaters;
        this.runningMovies = runningMovies;
    }

    public static void main(String[] args) {
        MovieBookingSystem bookingSystem = new MovieBookingSystem(new ArrayList<>(), new ArrayList<>());
        String movieID = addSampleData(bookingSystem);
        System.out.println("Sample shows loaded: " + bookingSystem.checkAvailabilityByMovie(movieID).size());

        List<Show> shows = bookingSystem.checkAvailabilityByMovie(movieID);
        showSeatsForShow(shows);

        // boolean bookingStatus = bookingSystem.bookMovie(
        //         movieID,
        //         shows.get(0).getMovie().getRunningTheaters().get(0).getTheaterID(),
        //         shows.get(0).getMovie().getRunningTheaters().get(0).getScreens().get(0).getScreenID(),
        //         List.of(shows.get(0).getSeats().get(0).get(0), shows.get(0).getSeats().get(1).get(1)),
        //         shows.get(0).getShowID()
        // );

        // System.out.println("Booking status: " + bookingStatus);
        // showSeatsForShow(shows);

        // simulate the concurrent booking scenario
        Runnable bookingTask1 = () -> {
            boolean status = bookingSystem.bookMovie(
                    movieID,
                    shows.get(0).getMovie().getRunningTheaters().get(0).getTheaterID(),
                    shows.get(0).getMovie().getRunningTheaters().get(0).getScreens().get(0).getScreenID(),
                    List.of(shows.get(0).getSeats().get(0).get(0)),
                    shows.get(0).getShowID()
            );
            System.out.println("Booking status from thread 1: " + status);
        };
        Runnable bookingTask2 = () -> {
            boolean status = bookingSystem.bookMovie(
                    movieID,
                    shows.get(0).getMovie().getRunningTheaters().get(0).getTheaterID(),
                    shows.get(0).getMovie().getRunningTheaters().get(0).getScreens().get(0).getScreenID(),
                    List.of(shows.get(0).getSeats().get(0).get(0)),
                    shows.get(0).getShowID()
            );
            System.out.println("Booking status from thread 2: " + status);
        };
        Thread thread1 = new Thread(bookingTask1);
        Thread thread2 = new Thread(bookingTask2);
        thread1.start();
        thread2.start();
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
        showSeatsForShow(shows);

    }

    private static void showSeatsForShow(List<Show> shows) {
        for (Show show : shows) {
            for (List<Seat> catList : show.getSeats()) {
                for (Seat seat : catList) {
                    System.out.print(seat.getSeatID() + " - " + seat.getBookingStatus() + " | " + seat.getSeatType() + " || " + seat.getRowCharacter() + " | " + seat.getSeatNo() + " || ");    
                }
            }
        }
    }

    private static String addSampleData(MovieBookingSystem bookingSystem) {
        Movie movie = new Movie(UUID.randomUUID().toString(), LocalDate.now(), 145);
        Theater theater = new Theater(
                UUID.randomUUID().toString(),
                "Whitefield",
                new ArrayList<>(),
                "Srinivasa"
        );
        Screen screen = new Screen(theater, UUID.randomUUID().toString(), "1");

        List<List<Seat>> seatsByType = new ArrayList<>();
        seatsByType.add(createSeats("G", SeatType.GOLD, 4));
        seatsByType.add(createSeats("P", SeatType.PLATINUM, 4));
        seatsByType.add(createSeats("D", SeatType.DIAMOND, 4));

        Show show = new Show(
                UUID.randomUUID().toString(),
                movie,
                LocalDate.now(),
                new Booking(UUID.randomUUID().toString(), new ArrayList<>()),
                LocalTime.of(19, 0),
                seatsByType,
                new ArrayList<>()
        );

        bookingSystem.addNewMovie(movie);
        bookingSystem.addNewTheater(theater);
        movie.addTheater(theater);
        theater.addScreen(screen);
        screen.addShow(show);
        return movie.getMovieID();
    }

    private static List<Seat> createSeats(String prefix, SeatType seatType, int count) {
        List<Seat> seats = new ArrayList<>();
        for (int seatNumber = 1; seatNumber <= count; seatNumber++) {
            seats.add(new Seat(
                    prefix + "-A" + seatNumber,
                    seatNumber,
                    seatType,
                    'A',
                    BookingStatus.AVAILABLE
            ));
        }
        return seats;
    }

    public synchronized boolean markSeatStatusHealper(List<Seat> seats, Show show, String seatID) {
        for (Seat s : seats) {
            if (!s.getSeatID().equals(seatID)) {
                continue;
            }
            if (s.isExpired()) {
                s.setBookingStatus(BookingStatus.AVAILABLE);
                show.removeLockForSeat(s);
            }
            if (s.getBookingStatus() == BookingStatus.AVAILABLE) {
                s.setBookingStatus(BookingStatus.PENDING);
                s.setTtl();
                show.addToLockedSeats(s);
                return true;
            }
            return false;
        }
        return false;
    }

    public synchronized boolean makePayment(List<Seat> seats, Show show) {
        for (Seat seat : seats) {
            if (seat.getBookingStatus() != BookingStatus.PENDING) {
                return false;
            }
        }
        for (Seat seat : seats) {
            seat.setBookingStatus(BookingStatus.RESERVED);
            show.removeLockForSeat(seat);
        }
        Ticket ticket = new Ticket(UUID.randomUUID().toString(), show, seats);
        show.addBooking(ticket);
        return true;
    }

    public synchronized boolean bookMovie(String movieID, String theaterID, String screenID, List<Seat> seats, String showID) {
        if (seats == null || seats.isEmpty()) return false;

        Theater theater = getTheaterIfAvailable(theaterID);
        if (theater == null) return false;
        for (Screen screen : theater.getScreens()) {
            if (screen.getScreenID().equals(screenID)) {
                List<Show> shows = screen.getShows();
                for (Show show : shows) {
                    if (show.getShowID().equals(showID)
                            && show.getMovie().getMovieID().equals(movieID)) {
                        List<List<Seat>> totalSeats = show.getSeats();
                        if (totalSeats.size() < 3) return false;

                        List<Seat> lockedSeats = new ArrayList<>();
                        for (Seat seat : seats) {
                            SeatType seatType = seat.getSeatType();
                            List<Seat> matchingSeats;
                            if (seatType == SeatType.GOLD) {
                                matchingSeats = totalSeats.get(0);
                            } else if (seatType == SeatType.PLATINUM) {
                                matchingSeats = totalSeats.get(1);
                            } else if (seatType == SeatType.DIAMOND) {
                                matchingSeats = totalSeats.get(2);
                            } else {
                                unlockSeats(show, lockedSeats);
                                return false;
                            }

                            if (!markSeatStatusHealper(matchingSeats, show, seat.getSeatID())) {
                                unlockSeats(show, lockedSeats);
                                return false;
                            }
                            for (Seat matchingSeat : matchingSeats) {
                                if (matchingSeat.getSeatID().equals(seat.getSeatID())) {
                                    lockedSeats.add(matchingSeat);
                                    break;
                                }
                            }
                        }
                        return makePayment(lockedSeats, show);
                    }
                }
            }
        }
        return false;
    }

    public synchronized List<List<List<Seat>>> getSeatsForTheaterByMovieID(String theaterID, String movieID) {
        List<List<List<Seat>>> availableShows = new ArrayList<>();
        Theater theater = getTheaterIfAvailable(theaterID);
        if (theater == null) return availableShows;
        for (Screen screen : theater.getScreens()) {
            List<Show> shows = screen.getShows();
            if (shows == null) continue;
            for (Show show : shows) {
                if (show.getMovie().getMovieID().equals(movieID)) {
                    availableShows.add(show.getSeats());
                }
            }
        }
        return availableShows;
    }

    private synchronized void unlockSeats(Show show, List<Seat> seats) {
        for (Seat seat : seats) {
            seat.setBookingStatus(BookingStatus.AVAILABLE);
            show.removeLockForSeat(seat);
        }
    }

    public Theater getTheaterIfAvailable(String theaterID) {
        for (Theater theater : theaters) {
            if (theater.getTheaterID().equals(theaterID)) return theater;
        }
        return null;
    }

    public List<Movie> getRunningMovies() {
        return Collections.unmodifiableList(new ArrayList<>(runningMovies));
    }

    public List<Show> checkAvailabilityByMovie(String movieID) {
        List<Show> availableShows = new ArrayList<>();
        Movie movie = getMovieIfRunning(movieID);
        if (movie == null) return null;
        List<Theater> runningTheaters = movie.getRunningTheaters();
        if (runningTheaters == null) return null;
        for (Theater theater : runningTheaters) {
            List<Screen> screens = theater.getScreens();
            if (screens == null) continue;
            for (Screen screen : screens) {
                List<Show> shows = screen.getShows();
                if (shows == null) continue;
                for (Show show : shows) {
                    if (show.getMovie().getMovieID().equals(movieID)) {
                        availableShows.add(show);
                    }
                }
            }
        }
        return availableShows;
    }
    public Movie getMovieIfRunning(String movieId) {
        for (Movie movie : runningMovies) {
            if (movie.getMovieID().equals(movieId)) return movie;
        }
        return null;
    }

    public synchronized void addNewMovie(Movie movie) {
        runningMovies.add(movie);
    }

    public synchronized void removeNewMovie(Movie movie) {
        runningMovies.remove(movie);
    }
    
    public synchronized void addNewTheater(Theater theater) {
        theaters.add(theater);
    }

    public synchronized void removeNewTheater(Theater theater) {
        theaters.remove(theater);
    }

}
