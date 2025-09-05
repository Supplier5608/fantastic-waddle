-- Add test admin user
-- Password is 'admin'
INSERT INTO users (username, email, password_hash, role, is_blocked)
VALUES 
('admin', 'admin@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ADMIN', false);
