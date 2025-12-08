package com.digirakshak.app.api;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\r\u00a8\u0006\u000e"}, d2 = {"Lcom/digirakshak/app/api/TRAIService;", "", "scanSMS", "Lretrofit2/Response;", "Lcom/digirakshak/app/api/TRAIScanResponse;", "sender", "", "content", "timestamp", "", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateSender", "Lcom/digirakshak/app/api/TRAIValidationResponse;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface TRAIService {
    
    @retrofit2.http.GET(value = "sms/scan")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object scanSMS(@retrofit2.http.Query(value = "sender")
    @org.jetbrains.annotations.NotNull()
    java.lang.String sender, @retrofit2.http.Query(value = "content")
    @org.jetbrains.annotations.NotNull()
    java.lang.String content, @retrofit2.http.Query(value = "timestamp")
    long timestamp, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.digirakshak.app.api.TRAIScanResponse>> $completion);
    
    @retrofit2.http.GET(value = "sms/validate")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object validateSender(@retrofit2.http.Query(value = "sender")
    @org.jetbrains.annotations.NotNull()
    java.lang.String sender, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.digirakshak.app.api.TRAIValidationResponse>> $completion);
}