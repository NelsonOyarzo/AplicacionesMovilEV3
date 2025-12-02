package com.example.tcgtracker.data;

/**
 * Singleton para proporcionar las instancias de Retrofit.
 * Ahora proporciona tanto el servicio de cartas como el de autenticación.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0013"}, d2 = {"Lcom/example/tcgtracker/data/ApiClient;", "", "()V", "authApiService", "Lcom/example/tcgtracker/data/AuthApiService;", "getAuthApiService", "()Lcom/example/tcgtracker/data/AuthApiService;", "authApiService$delegate", "Lkotlin/Lazy;", "cardApiService", "Lcom/example/tcgtracker/data/MyCardApiService;", "getCardApiService", "()Lcom/example/tcgtracker/data/MyCardApiService;", "cardApiService$delegate", "retrofit", "Lretrofit2/Retrofit;", "getRetrofit", "()Lretrofit2/Retrofit;", "retrofit$delegate", "app_debug"})
public final class ApiClient {
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.Lazy retrofit$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.Lazy cardApiService$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.Lazy authApiService$delegate = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.example.tcgtracker.data.ApiClient INSTANCE = null;
    
    private ApiClient() {
        super();
    }
    
    private final retrofit2.Retrofit getRetrofit() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.tcgtracker.data.MyCardApiService getCardApiService() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.tcgtracker.data.AuthApiService getAuthApiService() {
        return null;
    }
}