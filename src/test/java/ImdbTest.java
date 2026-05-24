import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.ClickOptions;
import org.testng.annotations.Test;
import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;

public class ImdbTest {
    // Timeout const so that the program does not wait for a response indefinitely.
    private static final Duration TIMEOUT = Duration.ofSeconds(10);
    @Test
    public void searchQaAndPrintCast() {


        // Opening IMDb
        open("https://www.imdb.com/");
        // Entering a "QA" in search bar
        $("input[name='q']").setValue("QA");

        // Waiting for movie title to appear
        $$("li[id^='react-autowhatever'] a[href*='/title/']")
                .first()
                .shouldBe(Condition.visible, TIMEOUT);

        // Collecting movies title names, because fist that was found it was Actor Kader Khan
        ElementsCollection items =
                $$("li[id^='react-autowhatever'] a[href*='/title/']");
        // Clicking on the first by JS
        items.first().click(ClickOptions.usingJavaScript());
        // Looking for actors from "Top Cast" by their unique data-testid.
        // By this we will ignore Director and Writers sheet
        ElementsCollection cast = $$("[data-testid='title-cast-item__actor']");

        // Waiting for first actor to appear on the screen
        cast.first().shouldBe(Condition.visible, TIMEOUT);

        // Printing 5 first actors
        int castCount = Math.min(cast.size(), 5);
        for (int i = 0; i < castCount; i++) {
            System.out.println(cast.get(i).getText());
        }
    }
}