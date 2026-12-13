CREATE TABLE IF NOT EXISTS customers (
    customerid VARCHAR(5) PRIMARY KEY,
    companyname VARCHAR(45) NOT NULL,
    address VARCHAR(70) NOT NULL,
    phone VARCHAR(35) NOT NULL,
    email VARCHAR(255),
    country VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS members (
    username VARCHAR(255) PRIMARY KEY,
    password VARCHAR(255),
    roles VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS apikey (
    clientid VARCHAR(255) PRIMARY KEY,
    key VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS customer_list (
    id SMALLINT PRIMARY KEY,
    name VARCHAR(255),
    address VARCHAR(255),
    phone VARCHAR(100),
    country VARCHAR(100)
);
