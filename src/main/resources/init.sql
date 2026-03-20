-- 初始化展示 --
INSERT INTO vendors (id, url, headers, body_template, timeout_ms) VALUES
                                                                      ('ad_system', 'https://ads.example.com/callback', '{"Content-Type":"application/json"}', '{"event":"register","user_id":{{payload.user_id}}}', 5000),
                                                                      ('crm', 'https://crm.example.com/contact/status', '{"Authorization":"Bearer token"}', '{"contact_id":{{payload.contact_id}},"status":"active"}', 5000);