package com.live.DashbaordProducer.controller;

import com.live.DashbaordProducer.model.Dashboard;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.stream.function.StreamBridge;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DashboardController {

    @Autowired
    private StreamBridge streamBridge;

    @Value("${spring.cloud.stream.bindings.producer-out-0.destination}")
    private String topicName;


//    @PostMapping("/send")
//    public String sendMessage(@RequestBody Dashboard dashboard) {
//        streamBridge.send(topicName, dashboard);
//        return "Message sent to Kafka topic: " + topicName;
//    }



//    @AsyncPublisher(
//            operation = @AsyncOperation(
//                    channelName = "producer-out-0",
//                    description = "Publishes dashboard event to Kafka topic"
//            )
//    )
//
//    @PostMapping("/send")
//    public String sendMessage(@RequestBody Dashboard dashboard) {
//        streamBridge.send(topicName, dashboard);
//        return "Message sent to Kafka topic: " + topicName;
//    }


//    @AsyncPublisher(operation = @AsyncOperation(
//            channelName = "producer-out-0",
//            description = "Publishes dashboard event to Kafka topic"
//    ))
//    @PostMapping("/send")
//    public Dashboard sendMessage(@RequestBody Dashboard dashboard) {
//        streamBridge.send(topicName, dashboard);
//        return dashboard;
//    }



    @PostMapping("/send")
    public String sendMessage(@RequestBody Dashboard dashboard) {
        streamBridge.send(topicName, dashboard);
        return "Message sent to Kafka topic: " + topicName;
    }

}
