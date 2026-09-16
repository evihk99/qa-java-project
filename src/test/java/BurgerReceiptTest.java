import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import java.util.regex.Pattern;

import static org.junit.Assert.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class BurgerReceiptTest {

    private static final String BUN_NAME = "Краторная булка N-200i";
    private static final String SAUCE_NAME = "Соус Spicy-X";
    private static final String FILLING_NAME = "Мясо бессмертных моллюсков Protostomia";

    private static final String LS = System.lineSeparator();

    private String receipt;

    @Mock
    private Bun bun;

    @Before
    public void setUp() {
        when(bun.getName()).thenReturn(BUN_NAME);

        Burger burger = new Burger();
        burger.setBuns(bun);
        burger.addIngredient(mockIngredient(IngredientType.SAUCE, SAUCE_NAME));
        burger.addIngredient(mockIngredient(IngredientType.FILLING, FILLING_NAME));
        receipt = burger.getReceipt();
    }

    private Ingredient mockIngredient(IngredientType type, String name) {
        Ingredient ingredient = mock(Ingredient.class);
        when(ingredient.getType()).thenReturn(type);
        when(ingredient.getName()).thenReturn(name);
        return ingredient;
    }

    @Test
    public void receiptStartWithBunNameLine() {
        String bunLine = String.format("(==== %s ====)", BUN_NAME);
        assertTrue("чек должен начинаться со строки с именем булки",
                receipt.startsWith(bunLine + LS));
    }

    @Test
    public void receiptContainBunNameTwice() {
        int count = receipt.split(Pattern.quote(BUN_NAME), -1).length - 1;
        assertEquals("имя булки должно встречаться ровно дважды", 2, count);
    }

    @Test
    public void receiptSauceInLowerCase() {
        assertTrue("тип SAUCE должен быть в нижнем регистре",
                receipt.contains("= sauce " + SAUCE_NAME + " ="));
    }

    @Test
    public void receiptFillingInLowerCase() {
        assertTrue("тип FILLING должен быть в нижнем регистре",
                receipt.contains("= filling " + FILLING_NAME + " ="));
    }

    @Test
    public void receiptHaveEmptyLineBeforePrice() {
        assertTrue("перед строкой Price должна быть пустая строка",
                receipt.contains(LS + LS + "Price:"));
    }

    @Test
    public void receiptFormatPriceWithSixDecimalPlaces() {
        Pattern pricePattern = Pattern.compile("Price: \\d+[.,]\\d{6}");
        assertTrue("цена должна быть отформатирована через %f (6 знаков после разделителя)",
                pricePattern.matcher(receipt).find());
    }
}
