INSERT INTO patient (name, gender, birth_date, email, blood_group)
VALUES
    ('Ava Johnson', 'Female', '1992-03-12', 'ava.johnson@example.com', 'A_POSITIVE'),
    ('Liam Carter', 'Male', '1988-07-25', 'liam.carter@example.com', 'O_NEGATIVE'),
    ('Sophia Patel', 'Female', '1995-11-08', 'sophia.patel@example.com', 'B_POSITIVE'),
    ('Ethan Walker', 'Male', '2000-02-19', 'ethan.walker@example.com', 'AB_POSITIVE'),
    ('Mia Rodriguez', 'Female', '1997-09-03', 'mia.rodriguez@example.com', 'O_POSITIVE'),
    ('Noah Anderson', 'Male', '1985-04-14', 'noah.anderson@example.com', 'A_NEGATIVE'),
    ('Isabella Kim', 'Female', '1993-06-30', 'isabella.kim@example.com', 'B_NEGATIVE'),
    ('James Bennett', 'Male', '1999-12-22', 'james.bennett@example.com', 'A_POSITIVE'),
    ('Emily Nguyen', 'Female', '1990-01-15', 'emily.nguyen@example.com', 'AB_NEGATIVE'),
    ('Oliver Harris', 'Male', '1996-08-27', 'oliver.harris@example.com', 'O_POSITIVE');

INSERT INTO doctor (name, specialization, email)
VALUES
    ('Dr. Rakesh Mehta', 'Cardiology', 'rakesh@example.com'),
    ('Dr. Arjun Nair', 'Orthopedic', 'arjun@example.com'),
    ('Dr. Sneha Kapoor', 'Dermatology', 'sneha@example.com');

INSERT INTO appointment (appointment_time, reason, doctor_id, patient_id)
VALUES
    ('2025-07-01 10:30:00', 'General Checkup', 1, 2),
    ('2025-07-02 10:30:00', 'General Checkup', 2, 2),
    ('2025-07-03 11:30:00', 'Skin Rash', 3, 3),
    ('2025-07-04 12:30:00', 'Knee Pain', 1, 1),
    ('2025-07-05 13:30:00', 'General Consultation', 1, 4),
    ('2025-07-06 14:30:00', 'Allergy', 2, 5);
