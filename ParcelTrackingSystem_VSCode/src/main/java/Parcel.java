public class Parcel {
    private int id;
    private String trackingId;
    private String sender;
    private String receiver;
    private String source;
    private String destination;
    private String parcelType;
    private String status;
    private String currentLocation;

    public Parcel(int id, String trackingId, String sender, String receiver,
                  String source, String destination, String parcelType,
                  String status, String currentLocation) {
        this.id = id;
        this.trackingId = trackingId;
        this.sender = sender;
        this.receiver = receiver;
        this.source = source;
        this.destination = destination;
        this.parcelType = parcelType;
        this.status = status;
        this.currentLocation = currentLocation;
    }

    public int getId() { return id; }
    public String getTrackingId() { return trackingId; }
    public String getSender() { return sender; }
    public String getReceiver() { return receiver; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public String getParcelType() { return parcelType; }
    public String getStatus() { return status; }
    public String getCurrentLocation() { return currentLocation; }
}
