package AppointmentDAO;

import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {

    // YOUR Method 1 - Member 5
    // Gets only PENDING requests for THIS admin - El's Beauty Lounge
    // SQL that Member 3 will connect to DB:
    // SELECT * FROM appointments WHERE admin_id = ? AND status = 'PENDING'
    public List<String[]> getPendingRequestsForAdmin(int adminId) {
        System.out.println("Getting PENDING requests for admin " + adminId);
        // Dummy until DB is connected by Member 1 & 3
        List<String[]> list = new ArrayList<>();
        list.add(new String[]{"1", "Chisomo K.", "Acrylic Nails", "Hazel", "30,000", "2026-12-30", "10:00", "PENDING"});
        list.add(new String[]{"2", "Vanessa M.", "Classic Lashes", "Thoko", "25,000", "2026-12-30", "11:30", "PENDING"});
        return list;
    }

    // YOUR Method 2 - Member 5
    // SQL: UPDATE appointments SET status = ? WHERE id = ?
    public boolean updateAppointmentStatus(int appointmentId, String newStatus) {
        System.out.println("Updating appointment #" + appointmentId + " to " + newStatus);
        // Later: run UPDATE in PostgreSQL, return true if 1 row changed
        return true;
    }
}