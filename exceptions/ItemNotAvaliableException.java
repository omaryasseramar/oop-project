//معناه ان العنصر غير متاح
package Exception;

public class ItemNotAvaliableException extends Exception {

    ItemNotAvaliableException(String message)
    {
        super(message);
    }
}