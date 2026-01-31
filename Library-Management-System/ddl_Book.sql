CREATE TABLE book
(
    id          INT AUTO_INCREMENT NOT NULL,
    title       VARCHAR(255)       NULL,
    author      VARCHAR(255)       NULL,
    year        INT                NOT NULL,
    genre       VARCHAR(255)       NULL,
    category_id INT                NOT NULL,
    CONSTRAINT pk_book PRIMARY KEY (id)
);

ALTER TABLE book
    ADD CONSTRAINT FK_BOOK_ON_CATEGORY FOREIGN KEY (category_id) REFERENCES category (id);