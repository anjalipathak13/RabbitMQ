package DefaultExchange;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

//sender-->
//connection
//channel
//exchange
//routingKey
public class Sender {
    public static void main(String agrs[]){
        String queueName="task";
        ConnectionFactory connectionFactory = new ConnectionFactory();
        connectionFactory.setHost("localhost");
        try(Connection connection = connectionFactory.newConnection();
            Channel channel= connection.createChannel();
        ){
            channel.queueDeclare(queueName,false,false,false,null);
            String message="anjali";
            channel.basicPublish("",queueName,null,message.getBytes(StandardCharsets.UTF_8));
            System.out.println("Sent Message Successfully");

        }catch(Exception exception){

        }
    }
}
