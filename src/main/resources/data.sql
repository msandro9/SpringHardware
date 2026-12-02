INSERT INTO hardware_type(name) VALUES ('Graphics');
INSERT INTO hardware_type(name) VALUES ('Processor');
INSERT INTO hardware_type(name) VALUES ('Memory');

INSERT INTO hardware(name, price, type_id) VALUES ('GPU', 100, 1);
INSERT INTO hardware(name, price, type_id) VALUES ('CPU', 80, 2);
INSERT INTO hardware(name, price, type_id) VALUES ('RAM', 60, 3);