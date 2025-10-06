package pradeepshah.SpringProject.demo.LLD.rideBooking;

/**
 * Design the core backend low-level design for a ride-hailing platform.
 * You need to model the system that supports:
 *
 * Rider booking a ride
 *
 * Driver accepting or rejecting rides
 *
 * Trip starting and ending
 *
 * Fare calculation
 *
 * Handling different vehicle types (e.g., Auto, Sedan, SUV)
 *
 * 1️⃣ Sequence Diagram Flow
 *
 * Steps covered:
 *
 * Rider requests a ride → CabSharing
 *
 * CabSharing finds nearby drivers → updates ride state to RideRequestedState
 *
 * Driver accepts → ride state becomes RideAcceptedState
 *
 * Ride starts → RideStartedState
 *
 * Ride ends → RideCompletedState
 *
 * Fare calculated using FareStrategy
 *
 * Notifications sent to rider & driver via Observer
 */



public class RideBookingMain {
}
