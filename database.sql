CREATE DATABASE IF NOT EXISTS voting_system;

USE voting_system;

CREATE TABLE voters (
    voter_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(100),
    has_voted BOOLEAN DEFAULT FALSE
);

CREATE TABLE candidates (
    candidate_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    election_id INT
);

CREATE TABLE votes (
    vote_id INT PRIMARY KEY AUTO_INCREMENT,
    voter_id INT,
    candidate_id INT,
    election_id INT,
    UNIQUE(voter_id, election_id)
);

INSERT INTO candidates(name, election_id)
VALUES
('Candidate A', 3),
('Candidate B', 3),
('Candidate C', 3);