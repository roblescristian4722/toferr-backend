CREATE TABLE about(
    id INT NOT NULL AUTO_INCREMENT,
    bio VARCHAR(600),
    total_years_of_exp DOUBLE NOT NULL,
    employer VARCHAR(100),
    employed BOOLEAN,
    location VARCHAR(200),

    PRIMARY KEY (id)
);