
INSERT INTO PRODUCT (NAME, BRAND, PRICE, CATEGORY, IMAGE, DESCRIPTION, RATING, CREATED_AT)
SELECT 'Stratocaster Player', 'Fender', 999.99, 'Electric Guitar', '/images/stratocaster-player.jpg', 'A versatile electric guitar known for its comfortable feel and iconic tone.', 4.9, '2026-11-20 10:30:00'
WHERE NOT EXISTS (SELECT 1 FROM PRODUCT WHERE NAME = 'Stratocaster Player');

INSERT INTO PRODUCT (NAME, BRAND, PRICE, CATEGORY, IMAGE, DESCRIPTION, RATING, CREATED_AT)
SELECT 'Stage Custom Drum Kit', 'Yamaha', 899.99, 'Drums', '/images/stage-custom.jpg', 'A reliable acoustic drum kit suitable for practice and live performances.', 4.7, '2026-11-20 11:00:00'
WHERE NOT EXISTS (SELECT 1 FROM PRODUCT WHERE NAME = 'Stage Custom Drum Kit');

INSERT INTO PRODUCT (NAME, BRAND, PRICE, CATEGORY, IMAGE, DESCRIPTION, RATING, CREATED_AT)
SELECT 'Juno-DS 61 Keyboard', 'Roland', 1099.99, 'Keyboard', '/images/juno-ds61.jpg', 'A portable synthesizer with a wide selection of sounds for musicians.', 4.6, '2026-11-20 11:30:00'
WHERE NOT EXISTS (SELECT 1 FROM PRODUCT WHERE NAME = 'Juno-DS 61 Keyboard');

INSERT INTO PRODUCT (NAME, BRAND, PRICE, CATEGORY, IMAGE, DESCRIPTION, RATING, CREATED_AT)
SELECT 'Precision Bass', 'Fender', 1199.99, 'Bass Guitar', '/images/precision-bass.jpg', 'A classic bass guitar delivering a deep and powerful sound.', 4.8, '2026-11-20 12:00:00'
WHERE NOT EXISTS (SELECT 1 FROM PRODUCT WHERE NAME = 'Precision Bass');

INSERT INTO PRODUCT (NAME, BRAND, PRICE, CATEGORY, IMAGE, DESCRIPTION, RATING, CREATED_AT)
SELECT 'Les Paul Studio', 'Gibson', 1599.99, 'Electric Guitar', '/images/les-paul-studio.jpg', 'A streamlined Les Paul featuring classic Gibson humbucker tones.', 4.5, '2026-11-20 12:30:00'
WHERE NOT EXISTS (SELECT 1 FROM PRODUCT WHERE NAME = 'Les Paul Studio');

INSERT INTO PRODUCT (NAME, BRAND, PRICE, CATEGORY, IMAGE, DESCRIPTION, RATING, CREATED_AT)
SELECT 'Player Telecaster', 'Fender', 949.99, 'Electric Guitar', '/images/player-telecaster.jpg', 'A classic Telecaster offering bright tones and a comfortable playing experience.', 4.7, '2026-11-20 13:00:00'
WHERE NOT EXISTS (SELECT 1 FROM PRODUCT WHERE NAME = 'Player Telecaster');

INSERT INTO PRODUCT (NAME, BRAND, PRICE, CATEGORY, IMAGE, DESCRIPTION, RATING, CREATED_AT)
SELECT 'SG Standard', 'Gibson', 1799.99, 'Electric Guitar', '/images/sg-standard.jpg', 'A lightweight electric guitar with powerful pickups and a distinctive design.', 4.8, '2026-11-20 13:30:00'
WHERE NOT EXISTS (SELECT 1 FROM PRODUCT WHERE NAME = 'SG Standard');

INSERT INTO PRODUCT (NAME, BRAND, PRICE, CATEGORY, IMAGE, DESCRIPTION, RATING, CREATED_AT)
SELECT 'TR-8S Rhythm Performer', 'Roland', 699.99, 'Drums', '/images/tr-8s.jpg', 'A versatile drum machine for creating electronic rhythms and beats.', 4.6, '2026-11-20 14:00:00'
WHERE NOT EXISTS (SELECT 1 FROM PRODUCT WHERE NAME = 'TR-8S Rhythm Performer');

INSERT INTO PRODUCT (NAME, BRAND, PRICE, CATEGORY, IMAGE, DESCRIPTION, RATING, CREATED_AT)
SELECT 'P-125 Digital Piano', 'Yamaha', 749.99, 'Keyboard', '/images/p-125.jpg', 'A compact digital piano with realistic piano sounds and weighted keys.', 4.9, '2026-11-20 14:30:00'
WHERE NOT EXISTS (SELECT 1 FROM PRODUCT WHERE NAME = 'P-125 Digital Piano');

INSERT INTO PRODUCT (NAME, BRAND, PRICE, CATEGORY, IMAGE, DESCRIPTION, RATING, CREATED_AT)
SELECT 'Player Jazz Bass', 'Fender', 1049.99, 'Bass Guitar', '/images/jazz-bass.png', 'A versatile bass guitar with a comfortable neck and clear, balanced tone.', 4.7, '2026-11-20 15:00:00'
WHERE NOT EXISTS (SELECT 1 FROM PRODUCT WHERE NAME = 'Player Jazz Bass');

INSERT INTO PRODUCT (NAME, BRAND, PRICE, CATEGORY, IMAGE, DESCRIPTION, RATING, CREATED_AT)
SELECT 'MIM Stratocaster', 'Fender', 1149.99, 'Electric Guitar', '/images/mim-stratocaster.jpg', 'A dependable electric guitar suitable for studio recording and live performance.', 4.4, '2026-11-20 15:30:00'
WHERE NOT EXISTS (SELECT 1 FROM PRODUCT WHERE NAME = 'MIM Stratocaster');

INSERT INTO PRODUCT (NAME, BRAND, PRICE, CATEGORY, IMAGE, DESCRIPTION, RATING, CREATED_AT)
SELECT 'Electronic Drum Kit DTX6K', 'Yamaha', 1299.99, 'Drums', '/images/dtx6k.jpg', 'An electronic drum kit offering expressive sounds and practice features.', 4.8, '2026-11-20 16:00:00'
WHERE NOT EXISTS (SELECT 1 FROM PRODUCT WHERE NAME = 'Electronic Drum Kit DTX6K');

INSERT INTO PRODUCT (NAME, BRAND, PRICE, CATEGORY, IMAGE, DESCRIPTION, RATING, CREATED_AT)
SELECT 'Fantom-06 Synthesizer', 'Roland', 1499.99, 'Keyboard', '/images/fantom-06.jpg', 'A performance synthesizer with a broad range of sounds and creative tools.', 4.9, '2026-11-20 16:30:00'
WHERE NOT EXISTS (SELECT 1 FROM PRODUCT WHERE NAME = 'Fantom-06 Synthesizer');

INSERT INTO PRODUCT (NAME, BRAND, PRICE, CATEGORY, IMAGE, DESCRIPTION, RATING, CREATED_AT)
SELECT 'Thunderbird Bass', 'Gibson', 1999.99, 'Bass Guitar', '/images/thunderbird-bass.jpg', 'A distinctive bass guitar known for its powerful low-end sound and unique shape.', 4.6, '2026-11-20 17:00:00'
WHERE NOT EXISTS (SELECT 1 FROM PRODUCT WHERE NAME = 'Thunderbird Bass');

INSERT INTO PRODUCT (NAME, BRAND, PRICE, CATEGORY, IMAGE, DESCRIPTION, RATING, CREATED_AT)
SELECT 'J-45 Standard Acoustic', 'Gibson', 2799.99, 'Acoustic Guitar', '/images/j45-standard.jpg', 'A premium acoustic guitar with a warm tone and excellent projection.', 4.9, '2026-11-20 17:30:00'
WHERE NOT EXISTS (SELECT 1 FROM PRODUCT WHERE NAME = 'J-45 Standard Acoustic');