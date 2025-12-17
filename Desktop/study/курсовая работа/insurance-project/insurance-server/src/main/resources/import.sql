INSERT INTO insurance_product (name, description, cost) VALUES
('ОСАГО', 'Обязательное страхование', 12990),
('ДМС', 'Медицинское страхование', 45900),
('КАСКО', 'Полное страхование авто', 52000);

INSERT INTO promotion (title, description) VALUES
('Скидка 20% на ДМС', 'Для новых клиентов'),
('Семейный пакет', 'Скидка при 2+ машинах');

INSERT INTO faq (question, answer) VALUES
('Как оформить?', 'Онлайн или в офисе'),
('Что при ДТП?', 'Звонить в ГИБДД и нам');

INSERT INTO location (city, offices_count, agents_count) VALUES
('Москва', 12, 45),
('Санкт-Петербург', 8, 30);