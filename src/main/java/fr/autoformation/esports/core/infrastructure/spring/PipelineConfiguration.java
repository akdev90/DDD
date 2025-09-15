package fr.autoformation.esports.core.infrastructure.spring;

import an.awesome.pipelinr.*;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PipelineConfiguration {

    @Bean
    Pipeline pipeline(
            ObjectProvider<Command.Handler> commandHandlers,
            ObjectProvider<Command.Middleware> middlewares,
            ObjectProvider<Notification.Handler> notificationHandler
    ){
        return new Pipelinr()
                .with(commandHandlers::orderedStream)
                .with(middlewares::orderedStream)
                .with(notificationHandler::orderedStream);
    }
}
