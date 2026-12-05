/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  User
 */

CREATE TABLE PROFILE 
(
    STUDENTID VARCHAR(20) NOT NULL,
    NAME VARCHAR(100),
    PROGRAMME VARCHAR(100),
    EMAIL VARCHAR(100),
    HOBBIES VARCHAR(255),
    INTRODUCTION VARCHAR(500),
    PRIMARY KEY (STUDENTID)
);