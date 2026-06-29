-- MySQL Administrator dump 1.4
--
-- ------------------------------------------------------
-- Server version	5.1.48-community


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;


--
-- Create schema talent_program_primefaces
--

CREATE DATABASE IF NOT EXISTS talent_program_primefaces;
USE talent_program_primefaces;

--
-- Definition of table `student_info`
--

DROP TABLE IF EXISTS `student_info`;
CREATE TABLE `student_info` (
  `id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `name` varchar(45) NOT NULL,
  `email` varchar(45) NOT NULL,
  `pass` varchar(45) NOT NULL,
  `dob` varchar(45) NOT NULL,
  `gender` char(5) NOT NULL,
  `ph` varchar(45) NOT NULL,
  `address` varchar(45) NOT NULL,
  `hobby` varchar(45) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=23 DEFAULT CHARSET=utf8;

--
-- Dumping data for table `student_info`
--

/*!40000 ALTER TABLE `student_info` DISABLE KEYS */;
INSERT INTO `student_info` (`id`,`name`,`email`,`pass`,`dob`,`gender`,`ph`,`address`,`hobby`) VALUES 
 (8,'aaerta','aueng@gmail.com','aaa','','M','(09) 425-834-662','erer','1'),
 (12,'aaaa','aa@gmail.com','aung','','M','(09) 425-832-466','a(B)','1'),
 (13,'aaaaa','a@gmail.com','123','','M','(09) 425-832-466','a(B)','1'),
 (14,'aaaaa','a@gmail.com','123','','M','(09) 425-832-466','a(B)','1'),
 (15,'llllll','ll@mail.com','123','','F','(09) 425-832-466','aa','1'),
 (16,'aaaa','ee@gmail.com','aung','','M','(09) 425-832-466','(09) 425-832-466','1'),
 (17,'asdf','asdf@gmail.com','aung','','F','(09) 425-832-466','123','1'),
 (18,'aaa','er@gmail.com','aung','','F','(09) 102-535-589','1(V)','12'),
 (19,'aasdf','asdf@gmail.com','aa','','F','(09) 425-832-466','1E','1'),
 (21,'eee32','e@gmail.com','aa','2003-06-24','M','(09) 425-832-466','adfsadf','1'),
 (22,'adf','adf@gmail.com','123','12-09-2000','F','(09) 425-832-466','1(V)','15');
/*!40000 ALTER TABLE `student_info` ENABLE KEYS */;




/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
