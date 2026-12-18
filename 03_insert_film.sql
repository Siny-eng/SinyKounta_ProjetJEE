-- I-2 : insertion d'un nouveau film dans stock.film
INSERT INTO stock.film
  (title, description, release_year, language_id, original_language_id,
   rental_duration, rental_rate, length, replacement_cost, rating, special_features)
VALUES
  ('TOUBA STORY', 'Un documentaire fictif sur la vie d''un DVD a Thies.', 2026, 1, NULL,
   5, 2.99, 95, 14.99, 'PG', 'Trailers,Commentaries');

-- Verifications (I-3)
SELECT * FROM stock.film_text WHERE title = 'TOUBA STORY';
SELECT FID, title, category, price FROM stock.film_list WHERE title = 'TOUBA STORY';
