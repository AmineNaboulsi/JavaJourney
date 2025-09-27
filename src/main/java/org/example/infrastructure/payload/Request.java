package org.example.infrastructure.payload;


import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

public class Request<T> implements Serializable {

    private String request_id;
    private Date timeStamp;

    private T body;

    public Request() {
        this.request_id = UUID.randomUUID().toString();
        this.timeStamp = new Date();
    }

    /**
     * @param body      body
     * @param requestID requestID
     * @param <T>       Template
     * @return ApiRequest
     */
    public static <T> Request<T> of(T body, String requestID) {
        Request<T> request = new Request<>();
        request.setRequestID(requestID == null ?
                UUID.randomUUID().toString() : requestID);
        request.setTimeStamp(new Date());
        request.setBody(body);
        return request;
    }


    /**
     * @param body      body
     * @param requestID requestID
     * @param canal     canal
     * @param <T>       template
     * @return ApiRequest
     */
    public static <T> Request<T> of(T body, String requestID, String canal) {
        Request<T> request = new Request<>();
        request.setRequestID(UUID.randomUUID().toString());
        request.setTimeStamp(new Date());
        request.setRequestID(requestID == null ?
                UUID.randomUUID().toString() : requestID);
        request.setBody(body);
        return request;
    }

    // GETTER SETTER
    public String getRequestID() {
        return request_id;
    }
    public void setRequestID(String requestID) {
        this.request_id = requestID;
    }
    public Date getTimeStamp() {
        return timeStamp;
    }
    public void setTimeStamp(Date timeStamp) {
        this.timeStamp = timeStamp;
    }
    public T getBody() {
        return body;
    }
    public void setBody(T body) {
        this.body = body;
    }
}
