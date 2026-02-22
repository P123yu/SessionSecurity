INSERT INTO db_schema.services VALUES (1, 'Authentication');
INSERT INTO db_schema.services VALUES (2, 'Electricity Billing');
INSERT INTO db_schema.services VALUES (3, 'Water Billing');

INSERT INTO db_schema.features VALUES (1, 'ENERGY_CONSUMER', '/generalConfig/energyMeter/consumer', 2, 'link');
INSERT INTO db_schema.features VALUES (2, 'ENERGY_METER', '/generalConfig/energyMeter/meter', 2, 'link');
INSERT INTO db_schema.features VALUES (3, 'USER_MANAGEMENT', '/generalConfig/userManagement', 1, 'link');
INSERT INTO db_schema.features VALUES (4, 'ENERGY_BILLING_TEMPLATES', '/advancedConfig/energyMeter/billDesign', 2, 'link');
INSERT INTO db_schema.features VALUES (5, 'ENERGY_BILLING_CYCLE', '/advancedConfig/energyMeter/billingCycleConfiguration', 2, 'link');
INSERT INTO db_schema.features VALUES (6, 'ENERGY_BILL_PARAMETER', '/advancedConfig/energyMeter/energyBillParameter', 2, 'link');
INSERT INTO db_schema.features VALUES (7, 'ENERGY_METER_TYPE', '/advancedConfig/energyMeter/meterType', 2, 'link');
INSERT INTO db_schema.features VALUES (8, 'ENERGY_METER_USAGE_TYPE', '/advancedConfig/energyMeter/meterUsageType', 2, 'link');
INSERT INTO db_schema.features VALUES (9, 'ENERGY_TARIFF', '/advancedConfig/energyMeter/tariff/tariff', 2, 'link');
INSERT INTO db_schema.features VALUES (10, 'ENERGY_TARIFF_SCHEDULE', '/advancedConfig/energyMeter/tariff/tariffSchedule', 2, 'link');
INSERT INTO db_schema.features VALUES (11, 'ENERGY_CATEGORY', '/advancedConfig/energyMeter/categoryConfiguration', 2, 'link');
INSERT INTO db_schema.features VALUES (12, 'ENERGY_SUBSTATION', '/advancedConfig/energyMeter/substationConfiguration', 2, 'link');
INSERT INTO db_schema.features VALUES (13, 'ENERGY_TRANSFORMER', '/advancedConfig/energyMeter/transformerConfiguration', 2, 'link');
INSERT INTO db_schema.features VALUES (14, 'ENERGY_FEEDER', '/advancedConfig/energyMeter/feederConfiguration', 2, 'link');
INSERT INTO db_schema.features VALUES (15, 'ENERGY_OUTPUT_PARAMETER', '/advancedConfig/energyMeter/outputParameter', 2, 'link');
INSERT INTO db_schema.features VALUES (16, 'ENERGY_VENDOR_CONFIGURATION', '/advancedConfig/energyMeter/vendorConfiguration', 2, 'link');
INSERT INTO db_schema.features VALUES (17, 'ENERGY_METER_READING', '/utilityManagement/energyMeter/meterReading', 2, 'link');
INSERT INTO db_schema.features VALUES (18, 'ENERGY_BILLING_DATA_ADJUSTMENT', '/utilityManagement/energyMeter/billingDataAdjustment', 2, 'link');
INSERT INTO db_schema.features VALUES (19, 'ENERGY_BILLING', '/billing/energyMeter/energyBilling', 2, 'link');
INSERT INTO db_schema.features VALUES (20, 'ENERGY_MANUAL_BILLING', '/billing/energyMeter/manualBilling', 2, 'link');
INSERT INTO db_schema.features VALUES (21, 'ENERGY_TOTAL_CONSUMPTION', '/billing/energyMeter/totalConsumption', 2, 'link');
INSERT INTO db_schema.features VALUES (22, 'ENERGY_BILLING_REPORT', '/report/energyMeter/energyBillingReport', 2, 'link');
INSERT INTO db_schema.features VALUES (23, 'WATER_VENDOR_CONFIGURATION', '/advancedConfig/waterMeter/vendorConfiguration', 3, 'link');
INSERT INTO db_schema.features VALUES (24, 'WATER_METER_TYPE', '/advancedConfig/waterMeter/meterType', 3, 'link');
INSERT INTO db_schema.features VALUES (25, 'WATER_METER_USAGE_TYPE', '/advancedConfig/waterMeter/meterUsageType', 3, 'link');
INSERT INTO db_schema.features VALUES (26, 'WATER_BILL_PARAMETER', '/advancedConfig/waterMeter/waterBillParameter', 3, 'link');
INSERT INTO db_schema.features VALUES (27, 'WATER_BILLING_TEMPLATES', '/advancedConfig/waterMeter/billDesign', 3, 'link');
INSERT INTO db_schema.features VALUES (28, 'WATER_BILLING_CYCLE', '/advancedConfig/waterMeter/billingCycleConfiguration', 3, 'link');
INSERT INTO db_schema.features VALUES (29, 'WATER_TARIFF', '/advancedConfig/waterMeter/tariff/tariff', 3, 'link');
INSERT INTO db_schema.features VALUES (30, 'WATER_TARIFF_SCHEDULE', '/advancedConfig/waterMeter/tariff/tariffSchedule', 3, 'link');
INSERT INTO db_schema.features VALUES (31, 'DASHBOARD', '/dashboard', 1, 'link');
INSERT INTO db_schema.features VALUES (32, 'ROLE_MANAGEMENT', '/generalConfig/roleManagement', 1, 'link');
INSERT INTO db_schema.features VALUES (33, 'WATER_BILL_REPORT', '/advancedConfig/waterMeter/billingReportParameter', 3, 'link');
INSERT INTO db_schema.features VALUES (34, 'WATER_OUTPUT_PARAMETER', '/advancedConfig/waterMeter/outputParameter', 3, 'link');
INSERT INTO db_schema.features VALUES (35, 'WATER_CONSUMER', '/generalConfig/waterMeter/consumer', 3, 'link');
INSERT INTO db_schema.features VALUES (36, 'WATER_METER', '/generalConfig/waterMeter/meter', 3, 'link');
INSERT INTO db_schema.features VALUES (37, 'WATER_METER_READING', '/utilityManagement/waterMeter/meterReading', 3, 'link');
INSERT INTO db_schema.features VALUES (38, 'WATER_BILLING_DATA_ADJUSTMENT', '/utilityManagement/waterMeter/billingDataAdjustment', 3, 'link');
INSERT INTO db_schema.features VALUES (39, 'WATER_BILLING', '/billing/waterMeter/waterBilling', 3, 'link');
INSERT INTO db_schema.features VALUES (40, 'WATER_MANUAL_BILLING', '/billing/waterMeter/manualBilling', 3, 'link');
INSERT INTO db_schema.features VALUES (41, 'ENERGY_REGION_CONFIGURATION', '/advancedConfig/energyMeter/regionConfiguration', 2, 'link');
INSERT INTO db_schema.features VALUES (42, 'ELECTRICITY_METER_READING_REPORT', '/report/energyMeter/electricityMeterReadingReport', 2, 'link');
INSERT INTO db_schema.features VALUES (43, 'WATER_BILLING_REPORT', '/report/waterMeter/waterBillingReport', 3, 'link');
INSERT INTO db_schema.features VALUES (44, 'WATER_METER_READING_REPORT', '/report/waterMeter/waterMeterReadingReport', 3, 'link');

INSERT INTO db_schema.user_type VALUES (1, 'Utility');
INSERT INTO db_schema.user_type VALUES (2, 'Customer');

INSERT INTO db_schema.roles VALUES (1, 'ADMIN', 1);
INSERT INTO db_schema.roles VALUES (2, 'consumer', 2);

INSERT INTO db_schema.users
(id, username, name, email, contact_number, password, login_date, user_type_id, role_id, created_by, updated_by, created_date, updated_date, is_active)
VALUES
    (1, 'SYSTEM', 'SYSTEM', 'system@gridbill.com', NULL, 'SYSTEM', NULL, 1, 1, NULL, NULL, CURRENT_TIMESTAMP, NULL, true),
    (2, 'admin', 'Admin', 'admin@cms.co.in', NULL, '$2a$10$HV73KFtLjr.noG8iioGf4uSwI9nyHqScb2r6kraM4Y7tqKvSoGEDe', NULL, 1, 1, NULL, NULL, CURRENT_TIMESTAMP, NULL, true);


INSERT INTO db_schema.role_feature_mapping VALUES (1, 1, 1);
INSERT INTO db_schema.role_feature_mapping VALUES (2, 1, 2);
INSERT INTO db_schema.role_feature_mapping VALUES (3, 1, 3);
INSERT INTO db_schema.role_feature_mapping VALUES (4, 1, 4);
INSERT INTO db_schema.role_feature_mapping VALUES (5, 1, 5);
INSERT INTO db_schema.role_feature_mapping VALUES (6, 1, 6);
INSERT INTO db_schema.role_feature_mapping VALUES (7, 1, 7);
INSERT INTO db_schema.role_feature_mapping VALUES (8, 1, 8);
INSERT INTO db_schema.role_feature_mapping VALUES (9, 1, 9);
INSERT INTO db_schema.role_feature_mapping VALUES (10, 1, 10);
INSERT INTO db_schema.role_feature_mapping VALUES (11, 1, 11);
INSERT INTO db_schema.role_feature_mapping VALUES (12, 1, 12);
INSERT INTO db_schema.role_feature_mapping VALUES (13, 1, 13);
INSERT INTO db_schema.role_feature_mapping VALUES (14, 1, 14);
INSERT INTO db_schema.role_feature_mapping VALUES (15, 1, 15);
INSERT INTO db_schema.role_feature_mapping VALUES (16, 1, 16);
INSERT INTO db_schema.role_feature_mapping VALUES (17, 1, 17);
INSERT INTO db_schema.role_feature_mapping VALUES (18, 1, 18);
INSERT INTO db_schema.role_feature_mapping VALUES (19, 1, 19);
INSERT INTO db_schema.role_feature_mapping VALUES (20, 1, 20);
INSERT INTO db_schema.role_feature_mapping VALUES (21, 1, 21);
INSERT INTO db_schema.role_feature_mapping VALUES (22, 1, 22);
INSERT INTO db_schema.role_feature_mapping VALUES (23, 1, 23);
INSERT INTO db_schema.role_feature_mapping VALUES (24, 1, 24);
INSERT INTO db_schema.role_feature_mapping VALUES (25, 1, 25);
INSERT INTO db_schema.role_feature_mapping VALUES (26, 1, 26);
INSERT INTO db_schema.role_feature_mapping VALUES (27, 1, 27);
INSERT INTO db_schema.role_feature_mapping VALUES (28, 1, 28);
INSERT INTO db_schema.role_feature_mapping VALUES (29, 1, 29);
INSERT INTO db_schema.role_feature_mapping VALUES (30, 1, 30);
INSERT INTO db_schema.role_feature_mapping VALUES (31, 1, 31);
INSERT INTO db_schema.role_feature_mapping VALUES (32, 1, 32);
INSERT INTO db_schema.role_feature_mapping VALUES (33, 1, 33);
INSERT INTO db_schema.role_feature_mapping VALUES (34, 1, 34);
INSERT INTO db_schema.role_feature_mapping VALUES (35, 1, 35);
INSERT INTO db_schema.role_feature_mapping VALUES (36, 1, 36);
INSERT INTO db_schema.role_feature_mapping VALUES (37, 1, 37);
INSERT INTO db_schema.role_feature_mapping VALUES (38, 1, 38);
INSERT INTO db_schema.role_feature_mapping VALUES (39, 1, 39);
INSERT INTO db_schema.role_feature_mapping VALUES (40, 1, 40);
INSERT INTO db_schema.role_feature_mapping VALUES (41, 1, 41);
INSERT INTO db_schema.role_feature_mapping VALUES (42, 1, 42);
INSERT INTO db_schema.role_feature_mapping VALUES (43, 1, 43);
INSERT INTO db_schema.role_feature_mapping VALUES (44, 1, 44);
INSERT INTO db_schema.role_feature_mapping VALUES (45, 2, 22);
INSERT INTO db_schema.role_feature_mapping VALUES (46, 2, 31);
INSERT INTO db_schema.role_feature_mapping VALUES (47, 2, 42);
INSERT INTO db_schema.role_feature_mapping VALUES (48, 2, 43);
INSERT INTO db_schema.role_feature_mapping VALUES (49, 2, 44);

INSERT INTO db_schema.user_type_feature_mapping VALUES (1, 1, 1);
INSERT INTO db_schema.user_type_feature_mapping VALUES (2, 1, 2);
INSERT INTO db_schema.user_type_feature_mapping VALUES (3, 1, 3);
INSERT INTO db_schema.user_type_feature_mapping VALUES (4, 1, 4);
INSERT INTO db_schema.user_type_feature_mapping VALUES (5, 1, 5);
INSERT INTO db_schema.user_type_feature_mapping VALUES (6, 1, 6);
INSERT INTO db_schema.user_type_feature_mapping VALUES (7, 1, 7);
INSERT INTO db_schema.user_type_feature_mapping VALUES (8, 1, 8);
INSERT INTO db_schema.user_type_feature_mapping VALUES (9, 1, 9);
INSERT INTO db_schema.user_type_feature_mapping VALUES (10, 1, 10);
INSERT INTO db_schema.user_type_feature_mapping VALUES (11, 1, 11);
INSERT INTO db_schema.user_type_feature_mapping VALUES (12, 1, 12);
INSERT INTO db_schema.user_type_feature_mapping VALUES (13, 1, 13);
INSERT INTO db_schema.user_type_feature_mapping VALUES (14, 1, 14);
INSERT INTO db_schema.user_type_feature_mapping VALUES (15, 1, 15);
INSERT INTO db_schema.user_type_feature_mapping VALUES (16, 1, 16);
INSERT INTO db_schema.user_type_feature_mapping VALUES (17, 1, 17);
INSERT INTO db_schema.user_type_feature_mapping VALUES (18, 1, 18);
INSERT INTO db_schema.user_type_feature_mapping VALUES (19, 1, 19);
INSERT INTO db_schema.user_type_feature_mapping VALUES (20, 1, 20);
INSERT INTO db_schema.user_type_feature_mapping VALUES (21, 1, 21);
INSERT INTO db_schema.user_type_feature_mapping VALUES (22, 1, 22);
INSERT INTO db_schema.user_type_feature_mapping VALUES (23, 1, 23);
INSERT INTO db_schema.user_type_feature_mapping VALUES (24, 1, 24);
INSERT INTO db_schema.user_type_feature_mapping VALUES (25, 1, 25);
INSERT INTO db_schema.user_type_feature_mapping VALUES (26, 1, 26);
INSERT INTO db_schema.user_type_feature_mapping VALUES (27, 1, 27);
INSERT INTO db_schema.user_type_feature_mapping VALUES (28, 1, 28);
INSERT INTO db_schema.user_type_feature_mapping VALUES (29, 1, 29);
INSERT INTO db_schema.user_type_feature_mapping VALUES (30, 1, 30);
INSERT INTO db_schema.user_type_feature_mapping VALUES (31, 1, 31);
INSERT INTO db_schema.user_type_feature_mapping VALUES (32, 2, 31);
INSERT INTO db_schema.user_type_feature_mapping VALUES (33, 1, 32);
INSERT INTO db_schema.user_type_feature_mapping VALUES (34, 1, 33);
INSERT INTO db_schema.user_type_feature_mapping VALUES (35, 1, 34);
INSERT INTO db_schema.user_type_feature_mapping VALUES (36, 1, 35);
INSERT INTO db_schema.user_type_feature_mapping VALUES (37, 1, 36);
INSERT INTO db_schema.user_type_feature_mapping VALUES (38, 1, 37);
INSERT INTO db_schema.user_type_feature_mapping VALUES (39, 1, 38);
INSERT INTO db_schema.user_type_feature_mapping VALUES (40, 1, 39);
INSERT INTO db_schema.user_type_feature_mapping VALUES (41, 1, 40);
INSERT INTO db_schema.user_type_feature_mapping VALUES (42, 1, 41);
INSERT INTO db_schema.user_type_feature_mapping VALUES (43, 1, 42);
INSERT INTO db_schema.user_type_feature_mapping VALUES (44, 1, 43);
INSERT INTO db_schema.user_type_feature_mapping VALUES (45, 1, 44);
INSERT INTO db_schema.user_type_feature_mapping VALUES (46, 2, 22);
INSERT INTO db_schema.user_type_feature_mapping VALUES (47, 2, 42);
INSERT INTO db_schema.user_type_feature_mapping VALUES (48, 2, 43);
INSERT INTO db_schema.user_type_feature_mapping VALUES (49, 2, 44);

SELECT pg_catalog.setval('db_schema.features_id_seq', 45, true);

SELECT pg_catalog.setval('db_schema.refresh_token_id_seq', 1, false);

SELECT pg_catalog.setval('db_schema.role_feature_mapping_id_seq', 50, true);

SELECT pg_catalog.setval('db_schema.roles_id_seq', 3, true);

SELECT pg_catalog.setval('db_schema.services_id_seq', 4, true);

SELECT pg_catalog.setval('db_schema.user_type_feature_mapping_id_seq', 50, true);

SELECT pg_catalog.setval('db_schema.user_type_id_seq', 3, true);

SELECT pg_catalog.setval('db_schema.users_id_seq', 3, true);
