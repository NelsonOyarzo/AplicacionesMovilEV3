package com.example.tcgtracker.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u000bJ\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u000eJ\u000e\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020\u000eJ\u000e\u0010$\u001a\u00020 2\u0006\u0010%\u001a\u00020\u000eJ\u000e\u0010&\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u000eJ\u000e\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020\u000eJ\u000e\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u000eJ\u0006\u0010,\u001a\u00020 J\u0006\u0010-\u001a\u00020 J\u0006\u0010.\u001a\u00020\u001cR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R#\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006/"}, d2 = {"Lcom/example/tcgtracker/viewmodel/CardViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_formUiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/tcgtracker/viewmodel/FormUiState;", "_listState", "Lcom/example/tcgtracker/viewmodel/UiState;", "", "Lcom/example/tcgtracker/model/Card;", "_mutationState", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "formUiState", "Lkotlinx/coroutines/flow/StateFlow;", "getFormUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "listState", "getListState", "mutationState", "Lkotlinx/coroutines/flow/SharedFlow;", "getMutationState", "()Lkotlinx/coroutines/flow/SharedFlow;", "repository", "Lcom/example/tcgtracker/repository/CardRepository;", "addCard", "Lkotlinx/coroutines/Job;", "deleteCard", "card", "loadCard", "", "cardId", "onImageUrlChange", "imageUrl", "onNameChange", "name", "onPriceChange", "price", "onRarityChange", "rarity", "onTypeChange", "type", "refreshCardsFromApi", "resetFormState", "updateCard", "app_debug"})
public final class CardViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.tcgtracker.repository.CardRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.tcgtracker.viewmodel.UiState<java.util.List<com.example.tcgtracker.model.Card>>> _listState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.tcgtracker.viewmodel.UiState<java.util.List<com.example.tcgtracker.model.Card>>> listState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.tcgtracker.viewmodel.FormUiState> _formUiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.tcgtracker.viewmodel.FormUiState> formUiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableSharedFlow<com.example.tcgtracker.viewmodel.UiState<java.lang.String>> _mutationState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.SharedFlow<com.example.tcgtracker.viewmodel.UiState<java.lang.String>> mutationState = null;
    
    public CardViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.tcgtracker.viewmodel.UiState<java.util.List<com.example.tcgtracker.model.Card>>> getListState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.tcgtracker.viewmodel.FormUiState> getFormUiState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.SharedFlow<com.example.tcgtracker.viewmodel.UiState<java.lang.String>> getMutationState() {
        return null;
    }
    
    public final void refreshCardsFromApi() {
    }
    
    public final void onNameChange(@org.jetbrains.annotations.NotNull()
    java.lang.String name) {
    }
    
    public final void onTypeChange(@org.jetbrains.annotations.NotNull()
    java.lang.String type) {
    }
    
    public final void onRarityChange(@org.jetbrains.annotations.NotNull()
    java.lang.String rarity) {
    }
    
    public final void onImageUrlChange(@org.jetbrains.annotations.NotNull()
    java.lang.String imageUrl) {
    }
    
    public final void onPriceChange(@org.jetbrains.annotations.NotNull()
    java.lang.String price) {
    }
    
    public final void loadCard(@org.jetbrains.annotations.NotNull()
    java.lang.String cardId) {
    }
    
    public final void resetFormState() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job addCard() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job updateCard() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job deleteCard(@org.jetbrains.annotations.NotNull()
    com.example.tcgtracker.model.Card card) {
        return null;
    }
}