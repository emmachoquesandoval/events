INSERT INTO event (title, description, location, start_date_time, end_date_time, status)
VALUES ('Introduccion a Java', 'Taller practico de Java para principiantes', 'Aula 101', '2027-03-10 10:00:00', '2027-03-10 12:00:00', 0),
       ('Desarrollo web', 'Encuentro sobre desarrollo de aplicaciones web', 'Auditorio', '2027-04-15 16:00:00', '2027-04-15 18:00:00', 0),
       ('Taller de Spring Boot', 'Practica de API REST con Spring Boot', 'Aula 201', '2027-05-05 10:00:00', '2027-05-05 12:00:00', 0),
       ('Hackathon del campus', 'Desarrollo colaborativo de un proyecto', 'Laboratorio', '2027-05-12 09:00:00', '2027-05-12 17:00:00', 0),
       ('Charla de seguridad digital', 'Buenas practicas de seguridad', 'Aula 102', '2027-05-20 11:00:00', '2027-05-20 12:30:00', 0);

INSERT INTO participant (name, email)
VALUES ('Emma Lopez', 'emma.lopez@example.com'),
       ('Roxana Choque', 'roxana.choque@example.com'),
       ('Camila Rojas', 'camila.rojas@example.com'),
       ('Diego Maradona', 'diego.maradona@example.com'),
       ('Lucia Fernandez', 'lucia.fernandez@example.com'),
       ('Mateo Gonzalez', 'mateo.gonzalez@example.com');

INSERT INTO registration (registration_date, status, event_id, participant_id)
VALUES ('2027-02-01', 0, (SELECT id FROM event WHERE title = 'Introduccion a Java'), (SELECT id FROM participant WHERE email = 'emma.lopez@example.com')),
       ('2027-02-02', 0, (SELECT id FROM event WHERE title = 'Desarrollo web'), (SELECT id FROM participant WHERE email = 'roxana.choque@example.com')),
       ('2027-03-01', 0, (SELECT id FROM event WHERE title = 'Taller de Spring Boot'), (SELECT id FROM participant WHERE email = 'lucia.fernandez@example.com')),
       ('2027-03-02', 0, (SELECT id FROM event WHERE title = 'Hackathon del campus'), (SELECT id FROM participant WHERE email = 'mateo.gonzalez@example.com'));