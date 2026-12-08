INSERT INTO hardware_type(name) VALUES ('Graphics');
INSERT INTO hardware_type(name) VALUES ('Processor');
INSERT INTO hardware_type(name) VALUES ('Memory');

INSERT INTO hardware(name, price, type_id) VALUES ('GPU', 100, 1);
INSERT INTO hardware(name, price, type_id) VALUES ('CPU', 80, 2);
INSERT INTO hardware(name, price, type_id) VALUES ('RAM', 60, 3);

INSERT INTO users(username, password) VALUES ('user', '$2a$10$GRLdNijSQMUvl/au9ofL.eDwmoohzzS7.rmNSJZ.0FxO/BTk76klW');
INSERT INTO users(username, password) VALUES ('admin', '$2a$10$GRLdNijSQMUvl/au9ofL.eDwmoohzzS7.rmNSJZ.0FxO/BTk76klW');
INSERT INTO users(username, password) VALUES ('read_only', '$2a$10$GRLdNijSQMUvl/au9ofL.eDwmoohzzS7.rmNSJZ.0FxO/BTk76klW');
INSERT INTO users(username, password) VALUES ('dummy', '$2a$10$GRLdNijSQMUvl/au9ofL.eDwmoohzzS7.rmNSJZ.0FxO/BTk76klW');

INSERT INTO roles(name) VALUES ('USER');
INSERT INTO roles(name) VALUES ('ADMIN');
INSERT INTO roles(name) VALUES ('READ_ONLY');
INSERT INTO roles(name) VALUES ('DUMMY');

INSERT INTO users_authority(user_id, authority_id) VALUES (1, 1);
INSERT INTO users_authority(user_id, authority_id) VALUES (2, 1);
INSERT INTO users_authority(user_id, authority_id) VALUES (2, 2);
INSERT INTO users_authority(user_id, authority_id) VALUES (3, 3);