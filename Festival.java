
public class Festival extends Event {

    public Festival(int eventId, String eventType, String name, String date, String time,
            double vipPrice, double goldPrice, double silverPrice,
            double bronzePrice, double generalAdmissionPrice, double cost,
            int vipPct, int goldPct, int silverPct, int bronzePct,
            int generalPct, int reservedExtraPct,
            Venue venue, boolean fireworksPlanned, double fireworksCost) {

        super(eventId, eventType, name, date, time,
                vipPrice, goldPrice, silverPrice, bronzePrice,
                generalAdmissionPrice, cost,
                vipPct, goldPct, silverPct, bronzePct,
                generalPct, reservedExtraPct,
                venue, fireworksPlanned, fireworksCost);
    }
}
