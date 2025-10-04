package br.edu.infnet.task_detail_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication
@EnableFeignClients
public class TaskDetailApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(TaskDetailApiApplication.class, args);
		

	}

}
