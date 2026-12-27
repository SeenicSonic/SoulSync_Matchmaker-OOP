-- ==========================================
-- SoulSync Matchmaker - Complete Database
-- ==========================================

CREATE DATABASE IF NOT EXISTS matchmaking_db;
USE matchmaking_db;

-- 1. Users table (Supports 3 roles: STANDARD, VIP, ADMIN)
CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role ENUM('STANDARD', 'VIP', 'ADMIN') NOT NULL DEFAULT 'STANDARD',
    gender VARCHAR(20) NOT NULL,
    gender_preference VARCHAR(20) NOT NULL DEFAULT 'Both',
    city VARCHAR(50) NOT NULL,
    dob DATE NOT NULL,
    contact_info VARCHAR(150) NOT NULL,
    is_verified BOOLEAN DEFAULT FALSE,
    is_active BOOLEAN DEFAULT TRUE,
    vip_expiry DATE NULL,
    university VARCHAR(100) NOT NULL DEFAULT 'Not Specified',
    faculty VARCHAR(100) NOT NULL DEFAULT 'Not Specified',
    year_of_study VARCHAR(30) NOT NULL DEFAULT '1st Year',
    photo_path VARCHAR(255) NULL,
    uni_id_path VARCHAR(255) NULL
);

-- 2. Interests table (One-to-many for compatibility matching)
CREATE TABLE user_interests (
    interest_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    interest_name VARCHAR(50) NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- 3. Swipes table (Tracks LIKE / PASS and daily limits)
CREATE TABLE swipes (
    swipe_id INT AUTO_INCREMENT PRIMARY KEY,
    swiper_id INT NOT NULL,
    target_id INT NOT NULL,
    action ENUM('LIKE', 'PASS') NOT NULL,
    swiped_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY unique_swipe (swiper_id, target_id),
    FOREIGN KEY (swiper_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (target_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- 4. Matches table (Created when two users LIKE each other)
CREATE TABLE matches (
    match_id INT AUTO_INCREMENT PRIMARY KEY,
    user1_id INT NOT NULL,
    user2_id INT NOT NULL,
    matched_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user1_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (user2_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- 5. Date Proposals table (Structured alternative to live chat)
CREATE TABLE date_proposals (
    proposal_id INT AUTO_INCREMENT PRIMARY KEY,
    match_id INT NOT NULL,
    sender_id INT NOT NULL,
    activity VARCHAR(50) NOT NULL,
    venue VARCHAR(100) NOT NULL,
    proposed_date DATETIME NOT NULL,
    status ENUM('PENDING', 'ACCEPTED', 'DECLINED') DEFAULT 'PENDING',
    FOREIGN KEY (match_id) REFERENCES matches(match_id) ON DELETE CASCADE,
    FOREIGN KEY (sender_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- 6. Reports table (For Admin moderation & account deactivation)
CREATE TABLE reports (
    report_id INT AUTO_INCREMENT PRIMARY KEY,
    reporter_id INT NOT NULL,
    reported_id INT NOT NULL,
    reason VARCHAR(255) NOT NULL,
    status ENUM('OPEN', 'RESOLVED') DEFAULT 'OPEN',
    FOREIGN KEY (reporter_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (reported_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- ==========================================
-- Sample Data for Testing & Submission
-- ==========================================

INSERT INTO users (
    full_name, email, password, role, gender, gender_preference,
    city, dob, contact_info, is_verified, is_active, vip_expiry,
    university, faculty, year_of_study, photo_path, uni_id_path
) VALUES
('System Admin', 'admin@soulsync.com', 'admin123', 'ADMIN', 'Other', 'Both',
 'Colombo', '1998-05-10', 'admin@soulsync.com', TRUE, TRUE, NULL,
 'Not Specified', 'Not Specified', '1st Year', NULL, NULL),

('Kasun Perera', 'kasun@gmail.com', 'pass123', 'VIP', 'Male', 'Girls',
 'Colombo', '2003-08-15', 'IG: @kasun_p | 0771234567', TRUE, TRUE, '2027-05-01',
 'University of Sri Jayewardenepura', 'Faculty of Computing', '1st Year', NULL, NULL),

('Nethmi Silva', 'nethmi@gmail.com', 'pass123', 'STANDARD', 'Female', 'Boys',
 'Colombo', '2004-02-20', 'IG: @nethmi_s | 0719876543', TRUE, TRUE, NULL,
 'University of Sri Jayewardenepura', 'Faculty of Computing', '1st Year', NULL, NULL),

('Ravindu Fernando', 'ravindu@gmail.com', 'pass123', 'STANDARD', 'Male', 'Girls',
 'Kandy', '2002-11-05', 'IG: @ravi_f | 0765554433', FALSE, TRUE, NULL,
 'University of Peradeniya', 'Faculty of Engineering', '2nd Year', NULL, NULL),

('Hiruni Jayawardena', 'hiruni@gmail.com', 'pass123', 'VIP', 'Female', 'Boys',
 'Kandy', '2003-07-12', 'IG: @hiruni_j | 0751112233', TRUE, TRUE, '2027-06-15',
 'University of Colombo', 'Faculty of Science', '2nd Year', NULL, NULL);

INSERT INTO user_interests (user_id, interest_name) VALUES
(2, 'Gaming'), (2, 'Music'), (2, 'Hiking'),
(3, 'Music'), (3, 'Hiking'), (3, 'Photography'),
(4, 'Gaming'), (4, 'Cricket'),
(5, 'Gaming'), (5, 'Music'), (5, 'Travel');

-- Pre-loaded swipe so logging in as Kasun and liking Nethmi triggers an instant match
INSERT INTO swipes (swiper_id, target_id, action) VALUES (3, 2, 'LIKE');