CREATE TABLE IF NOT EXISTS quiz_question (
                                             id INT AUTO_INCREMENT PRIMARY KEY,
                                             question VARCHAR(255) NOT NULL,
    option_a VARCHAR(255) NOT NULL,
    option_b VARCHAR(255) NOT NULL,
    option_c VARCHAR(255) NOT NULL,
    option_d VARCHAR(255) NOT NULL,
    correct_option CHAR(1) NOT NULL
    );


select * from quiz_question;
CREATE TABLE IF NOT EXISTS quiz_result (
                                           id INT AUTO_INCREMENT PRIMARY KEY,
                                           username VARCHAR(100),
    score INT,
    total INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );


select * from quiz_result;


