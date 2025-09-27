package org.example.infrastructure.payload;

import java.time.LocalDateTime;

public class Response<T> {

    private T body;
    private String requestID;
    private LocalDateTime timeStamp;

    /**
     * @param request request
     * @param body     body
     * @param <T>     template
     * @return ApiResponse
     */
    public static <T> Response<T> ok(Request<?> request, T body) {
        Response response = new Response<>();
        response.setRequestID(request.getRequestID());
        response.setTimeStamp(LocalDateTime.now());
        return response;
    }

    public static <T> Response<T> error(Request<?> request) {
        Response response = new Response<>();
        response.setRequestID(request.getRequestID());
        response.setTimeStamp(LocalDateTime.now());
        return response;
    }

    //GETTER SETTER
    public String getRequestID() {
        return this.requestID;
    }
    public void setRequestID(String requestID) {
        this.requestID = requestID;
    }
    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }
    public T getBody() {
        return body;
    }
    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }
}
