CREATE DATABASE IF NOT EXISTS parcel_tracking;
USE parcel_tracking;

CREATE TABLE IF NOT EXISTS parcels (
    id INT AUTO_INCREMENT PRIMARY KEY,
    tracking_id VARCHAR(30) NOT NULL UNIQUE,
    sender VARCHAR(100) NOT NULL,
    receiver VARCHAR(100) NOT NULL,
    source_location VARCHAR(100) NOT NULL,
    destination VARCHAR(100) NOT NULL,
    parcel_type VARCHAR(30) NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'Booked',
    current_location VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT IGNORE INTO parcels
    (tracking_id, sender, receiver, source_location, destination,
     parcel_type, status, current_location)
VALUES
    ('PT1001', 'Riyaz', 'Arjun', 'Hyderabad', 'Mumbai',
     'Package', 'Booked', 'Hyderabad'),
    ('PT1002', 'Ayesha', 'Rahul', 'Chennai', 'Bengaluru',
     'Document', 'In Transit', 'Chennai');
