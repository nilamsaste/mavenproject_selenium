package mavenprojectlog4j;

import java.io.IOException;

import org.apache.log4j.Appender;
import org.apache.log4j.ConsoleAppender;
import org.apache.log4j.FileAppender;
import org.apache.log4j.Layout;
import org.apache.log4j.Logger;
import org.apache.log4j.PatternLayout;
import org.apache.log4j.SimpleLayout;

public class log4j {

	static Logger log=Logger.getLogger(log4j.class.getName());
	
	public static void main(String[] args) throws IOException
	{
		Layout l=new PatternLayout();
		
		//Appender ap=new ConsoleAppender(l);
		
		//Appender ap=new FileAppender(l,"abc.txt");
		
		//Appender ap=new FileAppender(l,"E:\\SeleniumTesting\\log4j document\\pqr.txt");
		
	//	log.addAppender(ap);
		
		log.debug("main debug");
		log.info("main info");
		log.warn("main warn");
		log.error("main error");
	}

}
