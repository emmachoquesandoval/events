INSERT INTO event (title, description, location, start_date_time, end_date_time, status)
VALUES ('Introduccion a Java', 'Taller practico de Java para principiantes', 'Aula 101', '2027-03-10 10:00:00', '2027-03-10 12:00:00', 0),
       ('Desarrollo web', 'Encuentro sobre desarrollo de aplicaciones web', 'Auditorio', '2027-04-15 16:00:00', '2027-04-15 18:00:00', 0);

INSERT INTO participant (name, email)
VALUES ('Emma Lopez', 'emma.lopez@example.com'),
       ('Roxana Choque', 'roxana.choque@example.com');

INSERT INTO registration (registration_date, status, event_id, participant_id)
VALUES ('2027-02-01', 0, (SELECT id FROM event WHERE title = 'Introduccion a Java'), (SELECT id FROM participant WHERE email = 'emma.lopez@example.com')),
       ('2027-02-02', 0, (SELECT id FROM event WHERE title = 'Desarrollo web'), (SELECT id FROM participant WHERE email = 'roxana.choque@example.com'));
