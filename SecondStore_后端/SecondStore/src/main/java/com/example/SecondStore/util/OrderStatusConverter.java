package com.example.SecondStore.util;

public class OrderStatusConverter {
    // 定义所有的状态常量
    private static final int PENDING_PAYMENT = 0;
    private static final int CANCELLED_PAYMENT = 1;
    private static final int WAITING_FOR_SHIPMENT = 2;
    private static final int IN_TRANSIT = 3;
    private static final int RECEIVED = 4;
    private static final int RETURN_UNDER_REVIEW = 5;
    private static final int RETURNED = 6;
    private static final int REJECTED_RETURN = 7;
    private static final int COMPLETED = 8;

    // 静态方法，用于根据数字代码获取对应的描述字符串
    public static String getDescriptionByCode(int code) {
        switch (code) {
            case PENDING_PAYMENT:
                return "待支付";
            case CANCELLED_PAYMENT:
                return "取消支付";
            case WAITING_FOR_SHIPMENT:
                return "等待发货";
            case IN_TRANSIT:
                return "运输中";
            case RECEIVED:
                return "已收货";
            case RETURN_UNDER_REVIEW:
                return "退货审核中";
            case RETURNED:
                return "已退货";
            case REJECTED_RETURN:
                return "拒绝退货";
            case COMPLETED:
                return "已完成";
            default:
                return "未知状态";
                // 如果没有找到对应的状态，返回默认值
        }
    }
}