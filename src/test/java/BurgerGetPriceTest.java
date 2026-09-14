import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class BurgerGetPriceTest {

    private final float bunPrice;
    private final List<Float> ingredientPrices;
    private final float expectedPrice;

    private Burger burger;

    public BurgerGetPriceTest(float bunPrice, List<Float> ingredientPrices, float expectedPrice) {
        this.bunPrice = bunPrice;
        this.ingredientPrices = ingredientPrices;
        this.expectedPrice = expectedPrice;
    }

    @Parameterized.Parameters(name = "Булка={0}, Ингредиент={1}, Ожидаем={2}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {100f, Collections.emptyList(), 200f},
                {0f, Collections.emptyList(), 0f},
                {100f, Collections.singletonList(30f), 230f},
                {100f, Arrays.asList(30f, 20f), 250f},
                {100f, Arrays.asList(0f, 20f), 220f},
                {0f, Arrays.asList(10f, 5f), 15f},
                {10.5f, Arrays.asList(0.25f, 0.75f), 22f}
        });
    }

    @Before
    public void setUp() {
        burger = new Burger();
    }

    @Test
    public void getPriceTest() {
        burger.setBuns(new Bun("булка", bunPrice));

        for (Float price : ingredientPrices) {
            burger.addIngredient(new Ingredient(IngredientType.SAUCE, "ингредиент", price));
        }

        assertEquals(expectedPrice, burger.getPrice(), 0.0001f);
    }
}
