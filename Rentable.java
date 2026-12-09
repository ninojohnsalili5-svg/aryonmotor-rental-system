/**
 * Anything that can be rented out and later returned.
 */
public interface Rentable {

    /** Marks the item as rented for the given number of days. */
    void rent(int days);

    /** Marks the item as returned and available for rent again. */
    void returnItem();
}
