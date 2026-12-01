package shop.inahuy.customer.adapter.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import shop.inahuy.customer.application.ReadingService;
import shop.inahuy.customer.domain.ReadingPage;

@RestController
@RequestMapping("/api/customers/{customerId}/reading")
public class ReadingController {

    public record PageView(Long productId, int pageNumber, String content) {

        static PageView from(ReadingPage page) {
            return new PageView(page.getProductId(), page.getPageNumber(), page.getContent());
        }
    }

    private final ReadingService reading;

    public ReadingController(ReadingService reading) {
        this.reading = reading;
    }

    @GetMapping("/{productId}/pages/{pageNumber}")
    public PageView page(@PathVariable Long customerId,
                         @PathVariable Long productId,
                         @PathVariable int pageNumber) {
        return PageView.from(reading.readPage(customerId, productId, pageNumber));
    }
}