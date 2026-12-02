import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;

public class CynbitAssignment {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String[] pages = {
            "https://www.cynbit.in/",
            "https://www.cynbit.in/story",
            "https://www.cynbit.in/team",
            "https://www.cynbit.in/services",
            "https://www.cynbit.in/products",
            "https://www.cynbit.in/case-studies",
            "https://www.cynbit.in/careers",
            "https://www.cynbit.in/contact",
            "https://www.cynbit.in/blog",
            "https://www.cynbit.in/diaries",
            "https://www.cynbit.in/internship"
        };

        int pagesPassed = 0;
        int pagesFailed = 0;
        int potentialIssues = 0;


        for (int i = 0; i < pages.length; i++) {

            System.out.println("\nPAGE: " + pages[i]);
            long startTime = System.currentTimeMillis();

            try {
                driver.get(pages[i]);
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

                long loadTime = System.currentTimeMillis() - startTime;
                System.out.println("Page title: " + driver.getTitle());
                System.out.println("Navigation time (ms): " + loadTime);

                if (driver.getTitle() == null || driver.getTitle().trim().equals("")) {
                    System.out.println("WARNING: Page title is empty");
                    potentialIssues++;
                }

                if (driver.findElement(By.tagName("body")).isDisplayed()) {
                    System.out.println("PASS: Page body is visible");
                    pagesPassed++;
                } else {
                    System.out.println("FAIL: Page body is not visible");
                    pagesFailed++;
                    potentialIssues++;
                }

                List<WebElement> headings = driver.findElements(By.tagName("h1"));
                if (headings.size() == 0) {
                    System.out.println("CHECK: No H1 heading found");
                    potentialIssues++;
                } else {
                    System.out.println("PASS: H1 heading count: " + headings.size());
                }

                List<WebElement> images = driver.findElements(By.tagName("img"));
                System.out.println("Images found: " + images.size());

                for (int j = 0; j < images.size(); j++) {
                    String altText = images.get(j).getAttribute("alt");
                    if (altText == null || altText.trim().equals("")) {
                        System.out.println("ACCESSIBILITY CHECK: Image without alt text at index " + j);
                        potentialIssues++;
                    }
                    if (!images.get(j).isDisplayed()) {
                        System.out.println("VISUAL CHECK: Image not displayed at index " + j);
                        potentialIssues++;
                    }
                }

                List<WebElement> links = driver.findElements(By.tagName("a"));
                System.out.println("Links found: " + links.size());
                String[] linkUrls = new String[links.size()];
                int linkCount = 0;

                for (int j = 0; j < links.size(); j++) {
                    String href = links.get(j).getAttribute("href");
                    String linkText = links.get(j).getText();

                    if (href == null || href.trim().equals("")) {
                        System.out.println("CHECK: Link has empty href. Text: " + linkText);
                        potentialIssues++;
                    } else if (href.startsWith("https://www.cynbit.in/") || href.equals("https://www.cynbit.in")) {
                        if (linkCount < linkUrls.length) {
                            linkUrls[linkCount] = href;
                            linkCount++;
                        }
                    }

                    String target = links.get(j).getAttribute("target");
                    String rel = links.get(j).getAttribute("rel");
                    if ("_blank".equals(target) && (rel == null || !rel.contains("noopener"))) {
                        System.out.println("SECURITY CHECK: New-tab link may need rel=noopener. " + href);
                    }
                }

                int linksToTest = linkCount;
                if (linksToTest > 20) {
                    linksToTest = 20;
                }

                for (int j = 0; j < linksToTest; j++) {
                    try {
                        driver.get(linkUrls[j]);
                        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
                        if (driver.getTitle() == null || driver.getTitle().trim().equals("") || driver.getPageSource().length() < 100) {
                            System.out.println("CHECK: Internal link may lead to an incomplete page: " + linkUrls[j]);
                            potentialIssues++;
                        } else {
                            System.out.println("PASS: Internal destination opened: " + linkUrls[j]);
                        }
                    } catch (Exception e) {
                        System.out.println("CHECK: Internal destination could not be opened: " + linkUrls[j]);
                        potentialIssues++;
                    }
                }

                List<WebElement> buttons = driver.findElements(By.tagName("button"));
                System.out.println("Buttons found: " + buttons.size());
                for (int j = 0; j < buttons.size(); j++) {
                    if (!buttons.get(j).isDisplayed()) {
                        System.out.println("CHECK: Button is not visible at index " + j);
                        potentialIssues++;
                    }
                    if (!buttons.get(j).isEnabled()) {
                        System.out.println("INFO: Button is disabled at index " + j);
                    }
                }

                List<WebElement> forms = driver.findElements(By.tagName("form"));
                System.out.println("Forms found: " + forms.size());

                for (int j = 0; j < forms.size(); j++) {
                    List<WebElement> inputs = forms.get(j).findElements(By.tagName("input"));
                    List<WebElement> textareas = forms.get(j).findElements(By.tagName("textarea"));
                    List<WebElement> selects = forms.get(j).findElements(By.tagName("select"));

                    System.out.println("Form " + (j + 1) + " input count: " + inputs.size());
                    System.out.println("Form " + (j + 1) + " textarea count: " + textareas.size());
                    System.out.println("Form " + (j + 1) + " dropdown count: " + selects.size());

                    for (int k = 0; k < inputs.size(); k++) {
                        String type = inputs.get(k).getAttribute("type");
                        String id = inputs.get(k).getAttribute("id");
                        String ariaLabel = inputs.get(k).getAttribute("aria-label");
                        String required = inputs.get(k).getAttribute("required");

                        if (!inputs.get(k).isDisplayed()) {
                            System.out.println("CHECK: Form input is not visible. Form " + (j + 1));
                            potentialIssues++;
                        }

                        if (id != null && !id.equals("")) {
                            List<WebElement> labels = driver.findElements(By.xpath("//label[@for='" + id + "']"));
                            if (labels.size() == 0 && (ariaLabel == null || ariaLabel.equals(""))) {
                                System.out.println("ACCESSIBILITY CHECK: Input may not have an associated label. ID: " + id);
                                potentialIssues++;
                            }
                        } else if (ariaLabel == null || ariaLabel.equals("")) {
                            System.out.println("ACCESSIBILITY CHECK: Input has no ID or aria-label. Form " + (j + 1));
                            potentialIssues++;
                        }

                        System.out.println("Input type: " + type + ", required: " + required);
                    }
                }

            } catch (Exception e) {
                System.out.println("FAIL: Could not complete page checks: " + e.getMessage());
                pagesFailed++;
                potentialIssues++;
            }
        }


        driver.get("https://www.cynbit.in/");
        int[] widths = {1366, 1024, 768, 390, 360};

        for (int i = 0; i < widths.length; i++) {
            driver.manage().window().setSize(new Dimension(widths[i], 900));
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
                if (driver.findElement(By.tagName("body")).isDisplayed()) {
                    System.out.println("PASS: Body visible at width " + widths[i]);
                } else {
                    System.out.println("CHECK: Body not visible at width " + widths[i]);
                    potentialIssues++;
                }
            } catch (Exception e) {
                System.out.println("CHECK: Responsive check failed at width " + widths[i]);
                potentialIssues++;
            }
        }
        System.out.println("Page checks passed: " + pagesPassed);
        System.out.println("Page checks failed: " + pagesFailed);
        driver.quit();
    }
}
