-- Insert sample users (password is 'password' encrypted with BCrypt)
INSERT INTO users (email, password, first_name, last_name, role, created_at, updated_at) VALUES
('john.doe@example.com', '$2a$10$XptfskLsT1l/bRTLRiiCgejHqOpgXFreUnNUa35gJdCr2v2QbVFzu', 'John', 'Doe', 'USER', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('jane.smith@example.com', '$2a$10$XptfskLsT1l/bRTLRiiCgejHqOpgXFreUnNUa35gJdCr2v2QbVFzu', 'Jane', 'Smith', 'USER', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('admin@jobzy.com', '$2a$10$XptfskLsT1l/bRTLRiiCgejHqOpgXFreUnNUa35gJdCr2v2QbVFzu', 'Admin', 'User', 'ADMIN', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT (email) DO NOTHING;

-- Insert sample jobs
INSERT INTO jobs (title, company, location, job_type, salary, description, requirements, posted_at, is_active, experience_level, created_at, updated_at) VALUES
('Senior Frontend Engineer', 'Stripe', 'San Francisco, CA', 'Full-time', '$180k - $250k', 'Join our team to build the future of financial infrastructure. You will work on high-impact projects that power millions of businesses worldwide.', 'Strong knowledge of React, TypeScript, and modern web technologies. 5+ years of experience in frontend development.', CURRENT_TIMESTAMP - INTERVAL '2 hours', TRUE, 'Senior', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Product Designer', 'Figma', 'Remote', 'Full-time', '$140k - $200k', 'Design intuitive experiences for the worlds leading design tool. Collaborate with engineers and PMs to ship products used by millions of designers.', 'Expert in Figma, design systems, prototyping, and user research. Portfolio required.', CURRENT_TIMESTAMP - INTERVAL '4 hours', TRUE, 'Mid', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Backend Engineer', 'Linear', 'Remote (EU)', 'Full-time', '$150k - $220k', 'Build the fastest issue tracking tool for modern software teams. We value simplicity, speed, and beautiful software.', 'Experience with Go, PostgreSQL, Redis, and Kubernetes. Strong system design skills.', CURRENT_TIMESTAMP - INTERVAL '6 hours', TRUE, 'Senior', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Full Stack Developer', 'Vercel', 'New York, NY', 'Full-time', '$160k - $230k', 'Help developers build faster websites. Work on cutting-edge web infrastructure and developer tools.', 'Expertise in Next.js, React, TypeScript, and serverless technologies.', CURRENT_TIMESTAMP - INTERVAL '8 hours', TRUE, 'Senior', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Machine Learning Engineer', 'Anthropic', 'San Francisco, CA', 'Full-time', '$200k - $350k', 'Work on AI safety research and building reliable, interpretable, and steerable AI systems.', 'PhD or Masters in ML/AI, experience with PyTorch, Transformers, and RLHF.', CURRENT_TIMESTAMP - INTERVAL '1 day', TRUE, 'Senior', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('DevOps Engineer', 'Datadog', 'Boston, MA', 'Full-time', '$140k - $190k', 'Build and maintain infrastructure for the cloud monitoring platform. Scale systems handling petabytes of data.', 'Strong experience with Docker, Kubernetes, Terraform, AWS, and Go.', CURRENT_TIMESTAMP - INTERVAL '1 day', TRUE, 'Mid', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('iOS Engineer', 'Notion', 'San Francisco, CA', 'Full-time', '$170k - $240k', 'Build the Notion iOS app used by millions. Create delightful mobile experiences for productivity.', 'Expert in Swift, SwiftUI, iOS development, and Core Data.', CURRENT_TIMESTAMP - INTERVAL '2 days', TRUE, 'Senior', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Engineering Manager', 'Slack', 'Remote', 'Full-time', '$200k - $280k', 'Lead a team of talented engineers building features used by millions of teams worldwide.', '8+ years of engineering experience, 2+ years in leadership. Strong technical and people skills.', CURRENT_TIMESTAMP - INTERVAL '2 days', TRUE, 'Lead', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Frontend Developer', 'Shopify', 'Toronto, Canada', 'Full-time', '$120k - $170k', 'Build beautiful storefronts and merchant tools for millions of entrepreneurs.', 'Experience with React, TypeScript, GraphQL, and modern frontend tools.', CURRENT_TIMESTAMP - INTERVAL '3 days', TRUE, 'Mid', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Data Scientist', 'Netflix', 'Los Angeles, CA', 'Full-time', '$180k - $260k', 'Use data to improve content recommendations and personalization for 200M+ users.', 'PhD or Masters in Statistics/ML, Python, SQL, and experience with recommendation systems.', CURRENT_TIMESTAMP - INTERVAL '3 days', TRUE, 'Senior', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Software Engineer', 'Google', 'Mountain View, CA', 'Full-time', '$170k - $250k', 'Work on products that impact billions of users. Solve complex technical challenges at scale.', 'BS/MS in Computer Science, strong algorithms and data structures knowledge.', CURRENT_TIMESTAMP - INTERVAL '4 days', TRUE, 'Mid', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Security Engineer', 'Microsoft', 'Redmond, WA', 'Full-time', '$160k - $220k', 'Protect Microsoft products and services from security threats. Build security tools and frameworks.', 'Experience in application security, penetration testing, and secure coding practices.', CURRENT_TIMESTAMP - INTERVAL '5 days', TRUE, 'Senior', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Cloud Architect', 'Amazon Web Services', 'Seattle, WA', 'Full-time', '$190k - $280k', 'Design cloud solutions for enterprise customers. Lead technical engagements and architecture reviews.', '10+ years experience, AWS certifications, strong cloud architecture skills.', CURRENT_TIMESTAMP - INTERVAL '5 days', TRUE, 'Lead', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('UX Researcher', 'Airbnb', 'San Francisco, CA', 'Full-time', '$140k - $200k', 'Conduct user research to improve the Airbnb experience for hosts and guests.', 'Experience with qualitative and quantitative research methods. Psychology or HCI background preferred.', CURRENT_TIMESTAMP - INTERVAL '6 days', TRUE, 'Mid', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Backend Developer', 'Spotify', 'Stockholm, Sweden', 'Full-time', '€80k - €120k', 'Build backend services for music streaming serving 400M+ users.', 'Experience with Java, Python, microservices, and distributed systems.', CURRENT_TIMESTAMP - INTERVAL '7 days', TRUE, 'Mid', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT DO NOTHING;

-- Insert job skills
INSERT INTO job_skills (job_id, skill_name) VALUES
(1, 'React'), (1, 'TypeScript'), (1, 'Node.js'), (1, 'GraphQL'), (1, 'AWS'),
(2, 'Figma'), (2, 'Design Systems'), (2, 'Prototyping'), (2, 'User Research'),
(3, 'Go'), (3, 'PostgreSQL'), (3, 'Redis'), (3, 'Kubernetes'),
(4, 'Next.js'), (4, 'React'), (4, 'TypeScript'), (4, 'Vercel'), (4, 'Edge Functions'),
(5, 'Python'), (5, 'PyTorch'), (5, 'Transformers'), (5, 'RLHF'),
(6, 'Docker'), (6, 'Kubernetes'), (6, 'Terraform'), (6, 'AWS'), (6, 'Go'),
(7, 'Swift'), (7, 'SwiftUI'), (7, 'iOS'), (7, 'Core Data'),
(8, 'Leadership'), (8, 'Management'), (8, 'Architecture'), (8, 'Communication'),
(9, 'React'), (9, 'TypeScript'), (9, 'GraphQL'), (9, 'Frontend'),
(10, 'Python'), (10, 'SQL'), (10, 'Machine Learning'), (10, 'Statistics'),
(11, 'Java'), (11, 'Python'), (11, 'Algorithms'), (11, 'Data Structures'),
(12, 'Security'), (12, 'Penetration Testing'), (12, 'Secure Coding'),
(13, 'AWS'), (13, 'Cloud Architecture'), (13, 'System Design'), (13, 'Leadership'),
(14, 'UX Research'), (14, 'User Testing'), (14, 'Qualitative Research'),
(15, 'Java'), (15, 'Python'), (15, 'Microservices'), (15, 'Distributed Systems')
ON CONFLICT DO NOTHING;

-- Insert sample user skills for john.doe
INSERT INTO user_skills (user_id, skill_name, proficiency_level) VALUES
(1, 'React', 'Expert'),
(1, 'TypeScript', 'Advanced'),
(1, 'Node.js', 'Advanced'),
(1, 'GraphQL', 'Intermediate'),
(1, 'AWS', 'Intermediate'),
(1, 'Docker', 'Intermediate')
ON CONFLICT DO NOTHING;

-- Insert sample user skills for jane.smith
INSERT INTO user_skills (user_id, skill_name, proficiency_level) VALUES
(2, 'Python', 'Expert'),
(2, 'Java', 'Advanced'),
(2, 'PostgreSQL', 'Advanced'),
(2, 'Docker', 'Advanced'),
(2, 'Kubernetes', 'Intermediate'),
(2, 'AWS', 'Intermediate')
ON CONFLICT DO NOTHING;

-- Insert sample user preferences
INSERT INTO user_preferences (user_id, min_salary, max_salary, remote_only, experience_level) VALUES
(1, 150000, 250000, FALSE, 'Senior'),
(2, 140000, 220000, TRUE, 'Senior')
ON CONFLICT (user_id) DO NOTHING;

-- Insert preferred locations for john.doe
INSERT INTO preferred_locations (preference_id, location) VALUES
(1, 'San Francisco, CA'),
(1, 'New York, NY'),
(1, 'Remote')
ON CONFLICT DO NOTHING;

-- Insert preferred job types for john.doe
INSERT INTO preferred_job_types (preference_id, job_type) VALUES
(1, 'Full-time'),
(1, 'Contract')
ON CONFLICT DO NOTHING;

-- Insert preferred locations for jane.smith
INSERT INTO preferred_locations (preference_id, location) VALUES
(2, 'Remote'),
(2, 'Remote (EU)')
ON CONFLICT DO NOTHING;

-- Insert preferred job types for jane.smith
INSERT INTO preferred_job_types (preference_id, job_type) VALUES
(2, 'Full-time'),
(2, 'Remote')
ON CONFLICT DO NOTHING;
