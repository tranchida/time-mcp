package ai.openclaw.mcp.time;

import io.quarkiverse.mcp.server.Tool;
import io.quarkiverse.mcp.server.ToolArg;
import jakarta.inject.Singleton;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

/**
 * MCP Tool exposing time utilities for world capitals.
 */
@Singleton
public class TimeResource {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("HH:mm:ss (EEEE dd MMMM yyyy, zzz)");

    /** Mapping of capital names (lowercase) to their IANA timezone IDs. */
    private static final Map<String, String> CITY_ZONES = Map.ofEntries(
        Map.entry("paris",        "Europe/Paris"),
        Map.entry("london",       "Europe/London"),
        Map.entry("berlin",       "Europe/Berlin"),
        Map.entry("madrid",       "Europe/Madrid"),
        Map.entry("rome",         "Europe/Rome"),
        Map.entry("amsterdam",    "Europe/Amsterdam"),
        Map.entry("brussels",     "Europe/Brussels"),
        Map.entry("vienna",       "Europe/Vienna"),
        Map.entry("bern",         "Europe/Zurich"),
        Map.entry("zurich",       "Europe/Zurich"),
        Map.entry("lisbon",       "Europe/Lisbon"),
        Map.entry("athens",       "Europe/Athens"),
        Map.entry("warsaw",       "Europe/Warsaw"),
        Map.entry("prague",       "Europe/Prague"),
        Map.entry("budapest",     "Europe/Budapest"),
        Map.entry("stockholm",    "Europe/Stockholm"),
        Map.entry("oslo",         "Europe/Oslo"),
        Map.entry("copenhagen",   "Europe/Copenhagen"),
        Map.entry("helsinki",     "Europe/Helsinki"),
        Map.entry("moscow",       "Europe/Moscow"),
        Map.entry("istanbul",     "Europe/Istanbul"),
        Map.entry("cairo",        "Africa/Cairo"),
        Map.entry("lagos",        "Africa/Lagos"),
        Map.entry("nairobi",      "Africa/Nairobi"),
        Map.entry("johannesburg", "Africa/Johannesburg"),
        Map.entry("new york",     "America/New_York"),
        Map.entry("washington",   "America/New_York"),
        Map.entry("toronto",      "America/Toronto"),
        Map.entry("chicago",      "America/Chicago"),
        Map.entry("denver",       "America/Denver"),
        Map.entry("los angeles",  "America/Los_Angeles"),
        Map.entry("mexico city",  "America/Mexico_City"),
        Map.entry("havana",       "America/Havana"),
        Map.entry("lima",         "America/Lima"),
        Map.entry("bogota",       "America/Bogota"),
        Map.entry("buenos aires", "America/Argentina/Buenos_Aires"),
        Map.entry("santiago",     "America/Santiago"),
        Map.entry("brasilia",     "America/Sao_Paulo"),
        Map.entry("sao paulo",    "America/Sao_Paulo"),
        Map.entry("caracas",      "America/Caracas"),
        Map.entry("dubai",        "Asia/Dubai"),
        Map.entry("riyadh",       "Asia/Riyadh"),
        Map.entry("tehran",       "Asia/Tehran"),
        Map.entry("karachi",      "Asia/Karachi"),
        Map.entry("new delhi",    "Asia/Kolkata"),
        Map.entry("delhi",        "Asia/Kolkata"),
        Map.entry("mumbai",       "Asia/Kolkata"),
        Map.entry("dhaka",        "Asia/Dhaka"),
        Map.entry("colombo",      "Asia/Colombo"),
        Map.entry("bangkok",      "Asia/Bangkok"),
        Map.entry("jakarta",      "Asia/Jakarta"),
        Map.entry("singapore",    "Asia/Singapore"),
        Map.entry("kuala lumpur", "Asia/Kuala_Lumpur"),
        Map.entry("beijing",      "Asia/Shanghai"),
        Map.entry("shanghai",     "Asia/Shanghai"),
        Map.entry("hong kong",    "Asia/Hong_Kong"),
        Map.entry("taipei",       "Asia/Taipei"),
        Map.entry("seoul",        "Asia/Seoul"),
        Map.entry("tokyo",        "Asia/Tokyo"),
        Map.entry("manila",       "Asia/Manila"),
        Map.entry("kabul",        "Asia/Kabul"),
        Map.entry("tashkent",     "Asia/Tashkent"),
        Map.entry("ulaanbaatar",  "Asia/Ulaanbaatar"),
        Map.entry("sydney",       "Australia/Sydney"),
        Map.entry("melbourne",    "Australia/Melbourne"),
        Map.entry("canberra",     "Australia/Sydney"),
        Map.entry("auckland",     "Pacific/Auckland"),
        Map.entry("wellington",   "Pacific/Auckland"),
        Map.entry("honolulu",     "Pacific/Honolulu"),
        Map.entry("anchorage",    "America/Anchorage"),
        Map.entry("reykjavik",    "Atlantic/Reykjavik")
    );

    /**
     * Returns the current local time in the given capital city.
     *
     * @param city Name of the capital city (e.g. "Paris", "Tokyo", "New York")
     * @return Formatted local time string
     */
    @Tool(description = "Returns the current local time for a given world capital city.")
    public String getCurrentTime(
            @ToolArg(description = "Name of the capital city, e.g. 'Paris', 'Tokyo', 'New York'")
            String city) {

        String key = city.trim().toLowerCase();
        String zoneId = CITY_ZONES.get(key);

        if (zoneId == null) {
            return "Ville inconnue : '" + city + "'. Exemples supportés : Paris, Tokyo, New York, London, Dubai.";
        }

        ZonedDateTime now = ZonedDateTime.now(ZoneId.of(zoneId));
        return "Il est actuellement " + now.format(FORMATTER) + " à " + capitalize(city) + ".";
    }

    /**
     * Returns the time difference (in hours) between two capital cities.
     *
     * @param city1 First capital city
     * @param city2 Second capital city
     * @return Explanatory sentence about the time offset
     */
    @Tool(description = "Returns the time difference in hours between two world capital cities.")
    public String getTimeDifference(
            @ToolArg(description = "Name of the first capital city, e.g. 'Paris'")
            String city1,
            @ToolArg(description = "Name of the second capital city, e.g. 'Tokyo'")
            String city2) {

        String key1 = city1.trim().toLowerCase();
        String key2 = city2.trim().toLowerCase();

        String zoneId1 = CITY_ZONES.get(key1);
        String zoneId2 = CITY_ZONES.get(key2);

        if (zoneId1 == null) {
            return "Ville inconnue : '" + city1 + "'. Exemples supportés : Paris, Tokyo, New York, London, Dubai.";
        }
        if (zoneId2 == null) {
            return "Ville inconnue : '" + city2 + "'. Exemples supportés : Paris, Tokyo, New York, London, Dubai.";
        }

        ZonedDateTime now = ZonedDateTime.now();
        ZonedDateTime time1 = now.withZoneSameInstant(ZoneId.of(zoneId1));
        ZonedDateTime time2 = now.withZoneSameInstant(ZoneId.of(zoneId2));

        // Offset in seconds
        int offset1Seconds = time1.getOffset().getTotalSeconds();
        int offset2Seconds = time2.getOffset().getTotalSeconds();

        int diffSeconds = offset2Seconds - offset1Seconds;
        double diffHours = diffSeconds / 3600.0;

        String name1 = capitalize(city1);
        String name2 = capitalize(city2);

        if (diffSeconds == 0) {
            return name1 + " et " + name2 + " sont dans le même fuseau horaire (aucun décalage).";
        }

        String absHours;
        if (diffSeconds % 3600 == 0) {
            absHours = Math.abs((int) diffHours) + " heure" + (Math.abs(diffHours) > 1 ? "s" : "");
        } else {
            // Handle half-hour / quarter-hour offsets (e.g. India, Iran, Nepal)
            double abs = Math.abs(diffHours);
            absHours = formatFractionalHours(abs);
        }

        if (diffSeconds > 0) {
            return "Il y a " + absHours + " de décalage entre " + name1 + " et " + name2
                    + " (" + name2 + " est en avance sur " + name1 + ").";
        } else {
            return "Il y a " + absHours + " de décalage entre " + name1 + " et " + name2
                    + " (" + name1 + " est en avance sur " + name2 + ").";
        }
    }

    // -------------------------------------------------------------------------
    // Helpers
    // -------------------------------------------------------------------------

    private static String capitalize(String city) {
        if (city == null || city.isEmpty()) return city;
        String trimmed = city.trim();
        return Character.toUpperCase(trimmed.charAt(0)) + trimmed.substring(1).toLowerCase();
    }

    private static String formatFractionalHours(double absHours) {
        int hours = (int) absHours;
        int minutes = (int) Math.round((absHours - hours) * 60);
        if (minutes == 0) {
            return hours + " heure" + (hours > 1 ? "s" : "");
        } else if (hours == 0) {
            return minutes + " minutes";
        } else {
            return hours + "h" + String.format("%02d", minutes);
        }
    }
}
