import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ParcelService {

    public boolean addParcel(String trackingId, String sender, String receiver,
                              String source, String destination, String parcelType) {
        String sql = "INSERT INTO parcels " +
                "(tracking_id, sender, receiver, source_location, destination, parcel_type, status, current_location) " +
                "VALUES (?, ?, ?, ?, ?, ?, 'Booked', ?)";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, trackingId);
            ps.setString(2, sender);
            ps.setString(3, receiver);
            ps.setString(4, source);
            ps.setString(5, destination);
            ps.setString(6, parcelType);
            ps.setString(7, source);

            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Add parcel error: " + e.getMessage());
            return false;
        }
    }

    public Parcel findParcel(String trackingId) {
        String sql = "SELECT * FROM parcels WHERE tracking_id = ?";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, trackingId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Parcel(
                            rs.getInt("id"),
                            rs.getString("tracking_id"),
                            rs.getString("sender"),
                            rs.getString("receiver"),
                            rs.getString("source_location"),
                            rs.getString("destination"),
                            rs.getString("parcel_type"),
                            rs.getString("status"),
                            rs.getString("current_location")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Find parcel error: " + e.getMessage());
        }
        return null;
    }

    public boolean updateStatus(String trackingId, String status, String location) {
        String sql = "UPDATE parcels SET status = ?, current_location = ? WHERE tracking_id = ?";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setString(2, location);
            ps.setString(3, trackingId);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Update status error: " + e.getMessage());
            return false;
        }
    }

    public List<Parcel> getAllParcels() {
        List<Parcel> parcels = new ArrayList<>();
        String sql = "SELECT * FROM parcels ORDER BY id DESC";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                parcels.add(new Parcel(
                        rs.getInt("id"),
                        rs.getString("tracking_id"),
                        rs.getString("sender"),
                        rs.getString("receiver"),
                        rs.getString("source_location"),
                        rs.getString("destination"),
                        rs.getString("parcel_type"),
                        rs.getString("status"),
                        rs.getString("current_location")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Load parcels error: " + e.getMessage());
        }
        return parcels;
    }
}
