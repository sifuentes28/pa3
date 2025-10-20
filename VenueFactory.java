
public class VenueFactory {

    public static Venue createVenue(String name, int unavailablePct, String type, int capacity, double cost)
            throws InvalidVenueTypeException {

        switch (type.trim().toLowerCase()) {
            case "arena":
                return new Arena(name, unavailablePct, type, capacity, cost);
            case "stadium":
                return new Stadium(name, unavailablePct, type, capacity, cost);
            case "auditorium":
                return new Auditorium(name, unavailablePct, type, capacity, cost);
            case "open air":
            case "openair":
                return new OpenAir(name, unavailablePct, type, capacity, cost);
            case "field":
                return new Field(name, unavailablePct, type, capacity, cost);
            case "outdoor":
                return new Outdoor(name, unavailablePct, type, capacity, cost);
            default:
                throw new InvalidVenueTypeException("Unknown venue type: " + type);
        }
    }
}
