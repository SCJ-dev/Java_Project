/*M!999999\- enable the sandbox mode */ 
-- MariaDB dump 10.19  Distrib 10.11.16-MariaDB, for Win64 (AMD64)
--
-- Host: localhost    Database: real_project
-- ------------------------------------------------------
-- Server version	10.11.16-MariaDB

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `division`
--

DROP TABLE IF EXISTS `division`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `division` (
  `division_name` varchar(20) NOT NULL,
  `nickname` varchar(20) NOT NULL,
  `img_path` varchar(100) DEFAULT NULL,
  `defense_area` varchar(50) DEFAULT NULL,
  `subordinate_units` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`division_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `division`
--

LOCK TABLES `division` WRITE;
/*!40000 ALTER TABLE `division` DISABLE KEYS */;
INSERT INTO `division` VALUES
('12사단','을지부대','src/realproject/images/12사단.png','강원도 인제','제17보병여단, 제51보병여단, 제52보병여단, 포병여단'),
('15사단','승리부대','src/realproject/images/15사단.png','강원도 화천','제38보병여단, 제39보병여단, 제50보병여단, 포병여단'),
('17사단','번개부대','src/realproject/images/17사단.png','인천·김포','제100보병여단, 제101보병여단, 제102보병여단, 포병여단'),
('1사단','전진부대','src/realproject/images/1사단.png','경기도 파주','제11보병여단, 제12보병여단, 제15보병여단, 포병여단'),
('21사단','백두산부대','src/realproject/images/21사단.png','강원도 양구','제63보병여단, 제65보병여단, 제66보병여단, 포병여단'),
('22사단','율곡부대','src/realproject/images/22사단.png','강원도 고성','제53보병여단, 제55보병여단, 제56보병여단, 포병여단'),
('25사단','비룡부대','src/realproject/images/25사단.png','경기도 파주·양주','제70보병여단, 제71보병여단, 제72보병여단, 포병여단'),
('3사단','백골부대','src/realproject/images/3사단.png','강원도 철원','제18보병여단, 제22보병여단, 제23보병여단, 포병여단'),
('5사단','열쇠부대','src/realproject/images/5사단.png','경기도 연천','제27보병여단, 제35보병여단, 제36보병여단, 포병여단'),
('6사단','청성부대','src/realproject/images/6사단.png','강원도 철원','제2보병여단, 제7보병여단, 제19보병여단, 포병여단'),
('7사단','칠성부대','src/realproject/images/7사단.png','강원도 화천','제3보병여단, 제5보병여단, 제8보병여단, 포병여단'),
('9사단','백마부대','src/realproject/images/9사단.png','경기도 고양·파주','제28보병여단, 제29보병여단, 제30보병여단, 포병여단');
/*!40000 ALTER TABLE `division` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `soldier`
--

DROP TABLE IF EXISTS `soldier`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `soldier` (
  `army_num` varchar(20) NOT NULL,
  `name` varchar(20) NOT NULL,
  `rank_name` varchar(10) NOT NULL,
  `division_name` varchar(20) NOT NULL,
  `branch` varchar(20) NOT NULL,
  `position` varchar(20) NOT NULL,
  PRIMARY KEY (`army_num`),
  KEY `division_name` (`division_name`),
  CONSTRAINT `soldier_ibfk_1` FOREIGN KEY (`division_name`) REFERENCES `division` (`division_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `soldier`
--

LOCK TABLES `soldier` WRITE;
/*!40000 ALTER TABLE `soldier` DISABLE KEYS */;
INSERT INTO `soldier` VALUES
('22-10005002','김도윤','대위','7사단','보병','중대장'),
('22-10008001','송준영','중위','25사단','보병','소대장'),
('22-10015001','김영훈','대위','15사단','보병','중대장'),
('22-10017001','강민호','중위','17사단','보병','소대장'),
('22-10021001','오재원','대위','21사단','보병','중대장'),
('22-10022001','이천수','중위','22사단','보병','소대장'),
('23-10001004','정우성','중사','5사단','정보통신','통신반장'),
('23-10002005','박성민','중사','1사단','보병','행정보급관'),
('23-10003002','임동혁','하사','3사단','정보','정찰부사관'),
('23-10004003','윤서진','중위','6사단','보병','소대장'),
('23-10006002','류현진','하사','9사단','기갑','전차장'),
('23-10007002','정수빈','중사','12사단','보병','부소대장'),
('23-10008002','이영하','하사','25사단','정보통신','가설반장'),
('23-10015002','이동민','중사','15사단','보병','행정보급관'),
('23-10017002','윤태산','하사','17사단','공병','시설반장'),
('23-10021002','신동엽','중사','21사단','정보','정찰부사관'),
('23-10022002','박지성','하사','22사단','정보통신','통신반장'),
('24-70001001','김민수','병장','5사단','보병','분대장'),
('24-70001002','이서준','상병','5사단','보병','소총수'),
('24-70002001','최현우','병장','1사단','보병','분대장'),
('24-70002004','김태우','상병','1사단','포병','관측병'),
('24-70003001','장민재','상병','3사단','보병','기관총사수'),
('24-70003003','이준호','병장','3사단','보병','분대장'),
('24-70004001','한승민','병장','6사단','포병','포반장'),
('24-70004004','배진영','상병','6사단','기갑','전차조종수'),
('24-70005001','서지민','병장','7사단','보병','분대장'),
('24-70005003','임재현','상병','7사단','보병','K4사수'),
('24-70006003','양의지','병장','9사단','보병','분대장'),
('24-70006004','최정훈','상병','9사단','포병','포수'),
('24-70007001','권혁준','상병','12사단','공병','지뢰탐지병'),
('24-70007003','허경민','병장','12사단','정보','정찰병'),
('24-70008003','홍건희','병장','25사단','보병','분대장'),
('24-70008004','김택연','상병','25사단','포병','탄약수'),
('24-70015003','박주영','병장','15사단','보병','분대장'),
('24-70017003','장현준','상병','17사단','방공','방공운용병'),
('24-70021003','권민재','병장','21사단','보병','분대장'),
('24-70021004','황인범','상병','21사단','기갑','전차조종수'),
('24-70022003','손흥민','병장','22사단','보병','분대장'),
('25-70001003','조현수','일병','5사단','포병','측지병'),
('25-70001005','강동원','이등병','5사단','공병','야전공병'),
('25-70002002','강도현','일병','1사단','기갑','전차승무원'),
('25-70002003','윤재호','이등병','1사단','공병','전투공병'),
('25-70003004','정민석','일병','3사단','정보통신','무선통신병'),
('25-70003005','최지훈','이등병','3사단','보병','소총수'),
('25-70004002','오태양','상병','6사단','방공','방공운용병'),
('25-70004005','송지호','일병','6사단','보병','소총수'),
('25-70005004','한지성','일병','7사단','정보통신','통신병'),
('25-70005005','오승환','이등병','7사단','공병','전투공병'),
('25-70006001','신유진','일병','9사단','정보통신','무선통신병'),
('25-70006005','박건우','이등병','9사단','보병','소총수'),
('25-70007004','김재환','일병','12사단','보병','기관총사수'),
('25-70007005','곽빈','이등병','12사단','방공','방공운용병'),
('25-70008005','최지강','일병','25사단','보병','소총수'),
('25-70015004','정재원','일병','15사단','포병','관측병'),
('25-70015005','최현석','이등병','15사단','정보통신','무선통신병'),
('25-70017004','한지민','일병','17사단','보병','기관총사수'),
('25-70017005','서도현','이등병','17사단','보병','소총수'),
('25-70021005','안정환','일병','21사단','공병','지뢰탐지병'),
('25-70022004','이강인','일병','22사단','포병','측지병'),
('25-70022005','김민재','이등병','22사단','보병','소총수');
/*!40000 ALTER TABLE `soldier` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping routines for database 'real_project'
--
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'NO_ZERO_IN_DATE,NO_ZERO_DATE,NO_ENGINE_SUBSTITUTION' */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_register_soldier` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_general_ci */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_register_soldier`(
in p_army_num varchar(20),
in p_name varchar(20),
in p_rank_name varchar(10),
in p_division_name varchar(20),
in p_branch varchar(20),
in p_position varchar(20))
begin
insert into soldier values(p_army_num, p_name, p_rank_name, p_division_name, p_branch, p_position);
end ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-21 19:40:49
