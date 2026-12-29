package Controllers;

import javax.swing.JOptionPane;

public class AdminAppointmentController {

    private int adminId;

    public AdminAppointmentController(int adminId) {
        this.adminId = adminId;
    }

    // Called when Admin clicks Approve / Reject in El's Beauty Lounge panel
    public boolean updateStatus(int appointmentId, String newStatus) {
        // Step 1: Confirmation is done in the panel
        // Step 2: Later this will call AppointmentDAO.updateAppointmentStatus(id, newStatus)
        // For now, just show it works:
        System.out.println("Admin " + adminId + " changed appointment #" + appointmentId + " to " + newStatus);
        return true;
    }

    public int getAdminId() {
        return adminId;
    }
}