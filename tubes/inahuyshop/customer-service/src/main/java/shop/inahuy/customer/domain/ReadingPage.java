package shop.inahuy.customer.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "reading_pages")
public class ReadingPage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Column(name = "page_number", nullable = false)
    private int pageNumber;

    @Column(nullable = false)
    private String content;

    protected ReadingPage() {
    }

    public Long getProductId() {
        return productId;
    }

    public int getPageNumber() {
        return pageNumber;
    }

    public String getContent() {
        return content;
    }
}