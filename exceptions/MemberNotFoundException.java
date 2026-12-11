//معناه ان العضو غير موجود
package Exception;
public class MemberNotFoundException extends Exception
{
    MemberNotFoundException(String message)
    {
        super(message);
    }
    
}