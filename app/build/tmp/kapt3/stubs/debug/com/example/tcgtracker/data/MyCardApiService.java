package com.example.tcgtracker.data;

/**
 * Interfaz de Retrofit para el CRUD de Cartas.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0005J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00032\b\b\u0001\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ4\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u00102\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\nH\u00a7@\u00a2\u0006\u0002\u0010\u0013J\"\u0010\u0014\u001a\u00020\u00032\b\b\u0001\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0015\u00a8\u0006\u0016"}, d2 = {"Lcom/example/tcgtracker/data/MyCardApiService;", "", "addCard", "Lcom/example/tcgtracker/data/dto/CardDto;", "card", "(Lcom/example/tcgtracker/data/dto/CardDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCard", "Lretrofit2/Response;", "", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCardById", "getCards", "", "page", "", "size", "name", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCard", "(Ljava/lang/String;Lcom/example/tcgtracker/data/dto/CardDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface MyCardApiService {
    
    @retrofit2.http.GET(value = "api/cards")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCards(@retrofit2.http.Query(value = "page")
    int page, @retrofit2.http.Query(value = "size")
    int size, @retrofit2.http.Query(value = "name")
    @org.jetbrains.annotations.Nullable()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.tcgtracker.data.dto.CardDto>> $completion);
    
    @retrofit2.http.GET(value = "api/cards/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCardById(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.tcgtracker.data.dto.CardDto> $completion);
    
    @retrofit2.http.POST(value = "api/cards")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object addCard(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.tcgtracker.data.dto.CardDto card, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.tcgtracker.data.dto.CardDto> $completion);
    
    @retrofit2.http.PUT(value = "api/cards/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateCard(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.tcgtracker.data.dto.CardDto card, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.tcgtracker.data.dto.CardDto> $completion);
    
    @retrofit2.http.DELETE(value = "api/cards/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteCard(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<kotlin.Unit>> $completion);
    
    /**
     * Interfaz de Retrofit para el CRUD de Cartas.
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}