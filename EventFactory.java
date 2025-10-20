
public class EventFactory {

    public static Event createEvent(
            int eventId,
            String eventType,
            String name,
            String date,
            String time,
            double vip,
            double gold,
            double silver,
            double bronze,
            double ga,
            double cost,
            int vipPct,
            int goldPct,
            int silverPct,
            int bronzePct,
            int gaPct,
            int reservedPct,
            Venue venue,
            boolean fireworksPlanned,
            double fireworksCost) throws InvalidEventTypeException {

        switch (eventType.toLowerCase()) {
            case "concert":
                return new Concert(eventId, eventType, name, date, time,
                        vip, gold, silver, bronze, ga, cost,
                        vipPct, goldPct, silverPct, bronzePct, gaPct, reservedPct,
                        venue, fireworksPlanned, fireworksCost);

            case "festival":
                return new Festival(eventId, eventType, name, date, time,
                        vip, gold, silver, bronze, ga, cost,
                        vipPct, goldPct, silverPct, bronzePct, gaPct, reservedPct,
                        venue, fireworksPlanned, fireworksCost);

            case "sport":
                return new Sport(eventId, eventType, name, date, time,
                        vip, gold, silver, bronze, ga, cost,
                        vipPct, goldPct, silverPct, bronzePct, gaPct, reservedPct,
                        venue, fireworksPlanned, fireworksCost);

            default:
                throw new InvalidEventTypeException("Unknown event type: " + eventType);
        }
    }
}
