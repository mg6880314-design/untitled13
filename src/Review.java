public class Review {
    private int productId;
    private String customerName;
    private String comment;

    public Review(String comment, String customerName, int productId) {
        this.comment = comment;
        this.customerName = customerName;
        this.productId = productId;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    @Override
    public String toString() {
        return "Review{" +
                "comment='" + comment + '\'' +
                ", productId=" + productId +
                ", customerName='" + customerName + '\'' +
                '}';
    }
}
