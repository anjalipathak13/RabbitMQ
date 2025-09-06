package HeaderExchange;

import com.rabbitmq.client.AMQP;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.util.HashMap;
import java.util.Map;

public class Sender {
    public static void main(String args[]){
        ConnectionFactory cf= new ConnectionFactory();
        cf.setHost("localhost");
        try(Connection cn = cf.newConnection();
        Channel ch= cn.createChannel();
        ){
            final String EXCHANGE_NAME="logs-headers";
            final String message="hello";
            Map<String,Object> header= new HashMap<>();
            {
                header.put("format","pdf");
                header.put("type","report");
            }
            ch.exchangeDeclare(EXCHANGE_NAME,"headers");

            AMQP.BasicProperties props= new AMQP.BasicProperties.Builder().headers(header).build();
            ch.basicPublish(EXCHANGE_NAME,"",props,message.getBytes());
            System.out.println("Message sent with headers: " + header);
        }catch(Exception e)
        {

        }
    }
}
