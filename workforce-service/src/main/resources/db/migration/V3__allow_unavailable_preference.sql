ALTER TABLE availability DROP CONSTRAINT availability_preference_check;
ALTER TABLE availability ADD CONSTRAINT availability_preference_check
    CHECK (preference IN ('AVAILABLE', 'PREFERRED', 'UNAVAILABLE'));
