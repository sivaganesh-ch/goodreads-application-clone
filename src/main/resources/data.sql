INSERT INTO publisher(publisherName) VALUES('Publ1'),('Publ2'),('Publ3'),('Publ4'),('Publ5'),('Publ6'),('Publ7'),('Publ8');

INSERT INTO author(authorName) VALUES('Auth1'),('Auth2'),('Auth3'),('Auth4'),('Auth5'),('Auth6'),('Auth7'),('Auth8');

INSERT INTO book(name,imageUrl, publisherId) VALUES('A','url1',1),('B','url2',2),('C','url3',1),('D','url4',2),('E','url5',3),('F','url6',4),('G','url7',5),('H','url8',1);

INSERT INTO book_author(bookId, authorId) VALUES (1, 1);
INSERT INTO book_author(bookId, authorId) VALUES (2, 2);
INSERT INTO book_author(bookId, authorId) VALUES (2, 3);
INSERT INTO book_author(bookId, authorId) VALUES (3, 4);
INSERT INTO book_author(bookId, authorId) VALUES (3, 5);
INSERT INTO book_author(bookId, authorId) VALUES (4, 4);
INSERT INTO book_author(bookId, authorId) VALUES (5, 4);
INSERT INTO book_author(bookId, authorId) VALUES (5, 5);
INSERT INTO book_author(bookId, authorId) VALUES (6, 6);
INSERT INTO book_author(bookId, authorId) VALUES (7, 7);
INSERT INTO book_author(bookId, authorId) VALUES (8, 6);