class CardViewModelTest {

    private lateinit var viewModel: CardListViewModel

    @Before
    fun setup() {
        viewModel = CardListViewModel()
    }

    @Test
    fun `loadCards should populate LiveData`() {
        viewModel.loadCards()
        val result = viewModel.cards.value
        assert(result?.isNotEmpty() == true)
    }
}