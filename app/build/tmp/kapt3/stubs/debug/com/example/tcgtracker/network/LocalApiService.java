package com.example.tcgtracker.network;

/**
 * A Retrofit service interface for your local Spring Boot backend.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u00a7@\u00a2\u0006\u0002\u0010\rJ\"\u0010\u000e\u001a\u00020\u00032\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u000f\u00a8\u0006\u0010"}, d2 = {"Lcom/example/tcgtracker/network/LocalApiService;", "", "addCard", "Lcom/example/tcgtracker/model/Card;", "card", "(Lcom/example/tcgtracker/model/Card;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCard", "", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCards", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCard", "(ILcom/example/tcgtracker/model/Card;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface LocalApiService {
    
    @retrofit2.http.GET(value = "cards")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCards(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.tcgtracker.model.Card>> $completion);
    
    @retrofit2.http.POST(value = "cards")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object addCard(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.tcgtracker.model.Card card, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.tcgtracker.model.Card> $completion);
    
    @retrofit2.http.PUT(value = "cards/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateCard(@retrofit2.http.Path(value = "id")
    int id, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.tcgtracker.model.Card card, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.tcgtracker.model.Card> $completion);
    
    @retrofit2.http.DELETE(value = "cards/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteCard(@retrofit2.http.Path(value = "id")
    int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}