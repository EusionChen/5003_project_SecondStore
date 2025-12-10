package com.example.SecondStore.entity.vo;

import com.example.SecondStore.entity.Orders;
import com.example.SecondStore.util.OrderStatusConverter;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.PostConstruct;

@EqualsAndHashCode(callSuper = true)
@Data
public class OrdersInfo extends Orders {

    private static final Logger logger = LoggerFactory.getLogger(OrdersInfo.class);

    private Integer level;

    private String description;

    public enum OrderStatus {
        PENDING_PAYMENT(0, "待支付"),
        CANCELLED_PAYMENT(1, "取消支付"),
        WAITING_FOR_SHIPMENT(2, "等待发货"),
        IN_TRANSIT(3, "运输中"),
        RECEIVED(4, "已收货"),
        RETURN_UNDER_REVIEW(5, "退货审核中"),
        RETURNED(6, "已退货"),
        REJECTED_RETURN(7, "拒绝退货"),
        COMPLETED(8, "已完成");

        private final Integer code;
        private final String description;

        OrderStatus(Integer code, String description) {
            this.code = code;
            this.description = description;
        }

        public Integer getCode() {
            return code;
        }

        public String getDescription() {
            return description;
        }

    }

    /**
     * 根据 status 设置 description
     */
    public void setDescriptionBasedOnStatus() {
        Integer statusCode = getStatus();
        // 确保 getStatus() 返回正确的值 在controller层在调用
        logger.debug("Setting description based on status: {}" + getStatus());
        if (statusCode != null) {
            for (OrderStatus status : OrderStatus.values()) {
                if (status.getCode().equals(statusCode)) {
                    this.description = status.getDescription();
                    logger.debug("Description set to: " + this.description);
                    break;
                }
            }
        } else {
            logger.warn("Status is null for OrdersInfo with ID: {}", getId());
        }
    }

}
