INSERT IGNORE INTO institucion (id, emri, lloji, kontakti) VALUES
(1, 'Komuna e Prishtinës', 'KOMUNA', 'info@prishtina.example'),
(2, 'Ujësjellësi Rajonal Prishtina', 'UJESJELLESI', 'info@ujesjellesi.example'),
(3, 'Operatori i Energjisë', 'ENERGJETIKA', 'info@energjia.example'),
(4, 'Operatori i Telekomit', 'TELEKOMI', 'info@telekomi.example');

INSERT IGNORE INTO rruge (id, emri, komuna) VALUES
(1, 'Bulevardi Bill Klinton', 'Prishtinë'),
(2, 'Rruga Agim Ramadani', 'Prishtinë');

INSERT IGNORE INTO segment_rruge (id, kodi, km_fillimi, km_mbarimi, rruga_id) VALUES
(1, 'BK-01', 0.0, 1.5, 1),
(2, 'BK-02', 1.5, 3.2, 1),
(3, 'AR-01', 0.0, 0.8, 2);