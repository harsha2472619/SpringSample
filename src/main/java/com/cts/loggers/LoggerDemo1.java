package com.cts.loggers;
 
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
 
public class LoggerDemo1 {
 
	public static void main(String[] args) {
 
Logger logger=LoggerFactory.getLogger(LoggerDemo1.class);
 
Integer age = 23;
String name="Ramu";
//Logging the information
logger.info("At the age of {},  {} got his first job", age,name);

Student student = new Student();
student.setName("Harsha");
student.setRollno(21);
int r = student.getRollno();
System.out.println(student);
System.out.println(r);
 
 
	}
 
}
 
