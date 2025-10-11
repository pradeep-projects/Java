package pradeepshah.SpringProject.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import pradeepshah.SpringProject.demo.Config.LoggerConfig;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

@SpringBootApplication
public class SpringProjectApplication {
	public static void main(String[] args)  {
		SpringApplication.run(SpringProjectApplication.class, args);
		LoggerConfig logger  = LoggerConfig.getLoggerInstance();
	}


}

