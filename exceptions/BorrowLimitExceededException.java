//يظهر لما العضو يحاول يستعير عدد عناصر اكبر من الحد المسموح له
package Exception;
public class BorrowLimitExceededException extends Exception
{

    BorrowLimitExceededException(String message)
    {
        super(message);
    }

    
}