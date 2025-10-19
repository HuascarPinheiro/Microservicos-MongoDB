package br.com.hpinheiro.vendas.online.onlineconfig;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories(basePackages = "br.com.hpinheiro.vendas.online.repository")
public class MongoConfig {

}
