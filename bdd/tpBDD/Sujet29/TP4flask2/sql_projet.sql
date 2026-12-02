USE BDD_nfaouz;

SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS pneuVelo;
DROP TABLE IF EXISTS typePneuVelo;

SET FOREIGN_KEY_CHECKS = 1;

CREATE TABLE typePneuVelo
(
    typePneuVelo_id INT AUTO_INCREMENT,
    libelleType     VARCHAR(255) NOT NULL,
    PRIMARY KEY (typePneuVelo_id)
);

CREATE TABLE pneuVelo
(
    pneuVelo_id   INT AUTO_INCREMENT,
    nomPneu       VARCHAR(255) NOT NULL,
    fabricant     VARCHAR(255) NOT NULL,
    modelePneu    VARCHAR(255) NOT NULL,
    largeurPneu   DECIMAL(5, 2),
    diametreJante INT,
    dimension     VARCHAR(50),
    dateCreation  DATE,
    typePneu_id   INT,
    prixPneu      DECIMAL(10, 2),
    image         VARCHAR(255),
    PRIMARY KEY (pneuVelo_id),
    FOREIGN KEY (typePneu_id) REFERENCES typePneuVelo(typePneuVelo_id)
);

INSERT INTO typePneuVelo (typePneuVelo_id, libelleType)
VALUES (1, 'Ville'),
       (2, 'VTT'),
       (3, 'Route'),
       (4, 'Vélo électrique'),
       (5, 'Enfant');

INSERT INTO pneuVelo (pneuVelo_id, nomPneu, fabricant, modelePneu, largeurPneu, diametreJante, dimension, dateCreation, typePneu_id, prixPneu, image)
VALUES (1, 'Pneu velo Confort Michelin', 'Michelin', 'Pneu Michelin blanc et noir', 3.00, 65, '22 pouces', '2023-02-02', 1, 22.00, 'pneu_michelin_blanc_noir.png'),
       (2, 'Pneu VTT Crossmax', 'Mavic', 'Crossmax Pro', 2.40, 60, '29 pouces', '2023-02-02', 2, 55.00, 'pneu_VTT_crossmax.png'),
       (3, 'Pneu ville CityTouring', 'Continental', 'TourRide', 3.00, 62, '28 pouces', '2023-02-02', 1, 35.58, 'pneu_ville_touring.png'),
       (4, 'Pneu Route Ultrasport', 'Schwalbe', 'Ultrasport', 2.00, 70, '28 pouces', '2023-02-02', 3, 28.00, 'pneu_ultrasport.png'),
       (5, 'Pneu Cars', 'Michelin', 'Mich&Flash', 1.30, 15, '16 pouces', '2023-02-02', 5, 15.00, 'pneu_cars.png'),
       (6, 'Pneu Big Ben', 'Schwalbe', 'Ballon', 2.30, 30, '26 pouces', '2023-02-02', 4, 20.00, 'pneu_big_ben.png'),
       (7, 'Pneu Energy', 'Michelin', 'ElectrikRide', 3.00, 35, '29 pouces', '2023-02-02', 4, 22.64, 'pneu_energy.png'),
       (8, 'Pneu Touring Marathon', 'Schwalbe', 'Touring', 5.00, 55, '26 pouces', '2023-02-02', 3, 60.00, 'pneu_touring_marathon.png'),
       (9, 'Pneu VTT Ikon', 'Maxxis', 'EXO', 7.00, 63, '29 pouces', '2023-02-02', 2, 33.99, 'pneu_VTT_Ikon.png'),
       (10, 'Pneu Route Corsa', 'Veloflex', 'Corsa Evo', 2.00, 75, '25 pouces', '2023-02-02', 3, 49.26, 'pneu_route_corsa.png'),
       (11, 'Pneu velo Zig Zag', 'Oxford', 'Noir traditionnel', 3.20, 58, '26 pouces', '2023-02-02', 1, 10.00, 'pneu_velo_zig_zag.png'),
       (12, 'Pneu Kid Road', 'Bike Original', 'RoadTown', 1.50, 18, '18 pouces', '2023-02-02', 5, 12.00, 'pneu_kid_road.png'),
       (13, 'Pneu VTT Syerra', 'Vittoria', 'TLR G2', 3.00, 46, '27 pouces', '2023-02-02', 2, 44.99, 'pneu_VTT_syerra.png');



SELECT * FROM typePneuVelo ;
SELECT * FROM pneuVelo ;