ALTER TABLE packages
DROP CONSTRAINT IF EXISTS chk_packages_price_non_negative;

ALTER TABLE packages
ADD CONSTRAINT chk_packages_price_non_negative
CHECK (package_price >= 0);

ALTER TABLE payment
DROP CONSTRAINT IF EXISTS chk_payment_amount_positive;

ALTER TABLE payment
ADD CONSTRAINT chk_payment_amount_positive
CHECK (amount > 0);



-- =========================================================

-- 1. employee -> person (cascade)
ALTER TABLE employee
ADD CONSTRAINT fk_employee_person_cascade
FOREIGN KEY (person_id) REFERENCES person(person_id) ON DELETE CASCADE;

-- 2. client -> person (cascade)
ALTER TABLE client
ADD CONSTRAINT fk_client_person_cascade
FOREIGN KEY (person_id) REFERENCES person(person_id) ON DELETE CASCADE;

-- 3. person_phone -> person (cascade)
ALTER TABLE person_phone
ADD CONSTRAINT fk_person_phone_cascade
FOREIGN KEY (person_id) REFERENCES person(person_id) ON DELETE CASCADE;

-- 4. assigned_to -> employee (cascade)
ALTER TABLE assigned_to
ADD CONSTRAINT fk_assigned_to_employee_cascade
FOREIGN KEY (person_id) REFERENCES employee(person_id) ON DELETE CASCADE;

-- 5. assigned_to -> booking (cascade)
ALTER TABLE assigned_to
ADD CONSTRAINT fk_assigned_to_booking_cascade
FOREIGN KEY (booking_id) REFERENCES booking(booking_id) ON DELETE CASCADE;