package com.spring_ai.tool;

import java.util.HashMap;
import java.util.Map;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class OrderTool {

    private final Map<String,String> orders=Map.of(
        "1001","Order is shipped",
        "1002","Cancel",
        "1003","Request",
        "1004","Return"
    );

    @Tool(description = "This is used to get id and get the status of order")
    public String getOrderStatu(String getId){
        return orders.getOrDefault(getId,"order not found");
    }
    @Tool(description = "Cnacel the given order with Id")
    public String cancelOrder(String orderId){
        if(orders.containsKey(orderId)){
            return "Order cancel";
        }
        else{
            return "order not found";
        }
    }
    @Tool(description = "Count the order")
    public Integer countOrder(){
        return orders.size();
    }


}
