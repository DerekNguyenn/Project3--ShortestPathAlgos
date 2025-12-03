package Algorithms;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JTextField;
/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 *<pre>~
 * Class        Validation
 * File         Validation.java
 * Description  Validates entered values using regular expressions. See tutorial
 *              https://www.youtube.com/watch?v=sa-TUpSx1JA
 * @author      <i>Niko Culevski</i>
 * Environment  jdk 1.8.0_214; NetBeans IDE 11.3; Windows 10
 * Date         4/5/2021
 * History log  6/10/2013, 4/7/2020
 * @version     1.2.1
 * @see         java.util.regex.Matcher
 * @see         java.util.regex.Pattern
 * </pre>
 *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public class Validation 
{   
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       isDouble()
     * Description  Validates that double value is entered
     * @return      boolean
     * @param       fieldValue String
     * @author      <i>Niko Culevski</i>
     * @see         java.util.regex.Matcher
     * @see         java.util.regex.Pattern
     * Date         4/5/2021
     * History log  6/10/2013, 4/7/2020
     *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isDouble(String fieldValue)
    {
        Pattern pat = Pattern.compile("\\d+(\\.\\d+)?");
        Matcher mat = pat.matcher(fieldValue);
        return mat.matches();
    }
   
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    *<pre>
     * Method       isDouble()
     * Description  Overloaded, validates that double value is entered within
     *              the required range
     * @param       fieldValue String, input
     * @param       lower double, lower bound
     * @param       upper double, upper bound
     * @return      boolean
     * @author      <i>Niko Culevski</i>
     * @see         java.util.regex.Matcher
     * @see         java.util.regex.Pattern
     * Date         4/5/2021
     * History log  6/10/2013, 4/7/2020
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isDouble(String fieldValue, double lower, double upper)
    {
        boolean result = true;
        Pattern pat = Pattern.compile("\\d+(\\.\\d+)?");
        Matcher mat = pat.matcher(fieldValue);
        if(mat.matches())
        {
            try
            {
                //check range
                double num = Double.parseDouble(fieldValue);
                if(num < lower || num > upper)
                    result = false;
            }
            catch(NumberFormatException ex)
            {
                //something went wrong
                result = false;
            }
        }
        else
        {
            result = false;
        }
        return result;
        //return mat.matches();
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       isInteger()
     * Description  Validates that entered value is an integer
     * @return      boolean
     * @param       fieldValue String, input
     * @author      <i>Niko Culevski</i>
     * @see         java.util.regex.Matcher
     * @see         java.util.regex.Pattern
     * Date         4/5/2021
     * History log  6/10/2013, 4/7/2020
     *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isInteger(String fieldValue)
    {
        Pattern pat = Pattern.compile("\\d+");
        Matcher mat = pat.matcher(fieldValue);
        return mat.matches();   
    }
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       isInteger()
     * Description  Overloaded, validates that entered value is an integer
     *              within the required range
     * @return      boolean
     * @param       fieldValue String, input
     * @param       lower int, lower bound
     * @param       upper int, upper bound
     * @author      <i>Niko Culevski</i>
     * @see         java.util.regex.Matcher
     * @see         java.util.regex.Pattern
     * Date         4/5/2021
     * History log  6/10/2013, 4/7/2020
     *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isInteger(String fieldValue, int lower, int upper)
    {
        boolean result = true;
        Pattern pat = Pattern.compile("\\d+");
        Matcher mat = pat.matcher(fieldValue);
        if(mat.matches())
        {
            try
            {
                int num = Integer.parseInt(fieldValue);
                if(num < lower || num > upper)      //check range
                    result = false;
            }
            catch(NumberFormatException ex)
            {
                result = false;
            }
        }
        else
        {
            result = false;
        }
        return result;           
    }
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       isEmpty()
     * Description  Validates that JTextField is not empty
     * @return      boolean
     * @param       fieldValue: JTextField, imput
     * @author      <i>Niko Culevski</i>
     * @see         java.util.regex.Matcher
     * @see         java.util.regex.Pattern
     * @see         javax.swing.JTextField
     * Date         4/5/2021
     * History log  6/10/2013, 4/7/2020
     *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isEmpty(JTextField fieldValue)
    {
        String input = fieldValue.getText();
        return input.length() <= 0 || input.equals("");
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       isValidName()
     * Description  Validates that JTextField is a valid name consisting of 
     *              only letters and spaces with minimum 2 and maximum 40
     *              letters.
     * @return      boolean
     * @param       input: JTextField, input
     * @author      <i>Niko Culevski</i>
     * @see         java.util.regex.Matcher
     * @see         java.util.regex.Pattern
     * @see         javax.swing.JTextField
     * Date         4/5/2021
     * History log  6/10/2013, 4/7/2020
     * </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isValidName(String input)
    {
        final short MAX_LENGTH = 32;
        final short MIN_LENGTH = 2;
        boolean result = true;
        if(input.equals("") || input.length() < MIN_LENGTH || 
                input.length() > MAX_LENGTH || input.equals(null))
            return false;
        //Letters and spaces in unicode only
        //String regx = "\\^[a-zA-Z '.-]*$"; //"\\^[a-zA-Z '.-]{3,30}$";      
        //String regx = "\\[a-zA-Z]+(?:[\\s-][a-zA-Z]+)*$";
        String regx =  "^[\\p{L} _.'-]+$";     //"^\\p{Lu}\\p{L}*(?:[\\s-]\\p{Lu}\\p{L}*)*$";
        Pattern pat = Pattern.compile(regx,Pattern.CASE_INSENSITIVE);
        Matcher mat = pat.matcher(input);    
        result = mat.matches();
        return result;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       isValidName()--overloaded
     * Description  Validates that JTextField is a valid name consisting of 
     *              only letters and spaces with minimum and maximum as provide
     *              parameters.
     * @return      true or false boolean
     * @param       input JTextField
     * @param       lower int
     * @param       upper int
     * @author      <i>Niko Culevski</i>
     * @see         java.util.regex.Matcher
     * @see         java.util.regex.Pattern
     * @see         javax.swing.JTextField
     * Date         4/5/2021
     * History log  6/10/2013, 4/7/2020
     * </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isValidName(String input, int lower, int upper)
    {
        boolean result = true;
        if(input.equals("") || input.length() < lower || 
                input.length() > upper || input.equals(null))
            return false;
        //Letters and spaces in unicode only
        //String regx = "\\^[a-zA-Z '.-]*$"; //"\\^[a-zA-Z '.-]{3,30}$";      
        //String regx = "\\[a-zA-Z]+(?:[\\s-][a-zA-Z]+)*$";
        String regx =  "^[\\p{L} _.'-]+$";     //"^\\p{Lu}\\p{L}*(?:[\\s-]\\p{Lu}\\p{L}*)*$";
        Pattern pat = Pattern.compile(regx,Pattern.CASE_INSENSITIVE);
        Matcher mat = pat.matcher(input);    
        result = mat.matches();
        return result;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       isValidZip()
     * Description  Validates that JTextField is a valid zip code consisting of 
     *              only 5 digits or 5 digits plus - and 4 more digits.
     * @return      true or false boolean
     * @param       input JTextField
     * @author      <i>Niko Culevski</i>
     * @see         java.util.regex.Matcher
     * @see         java.util.regex.Pattern
     * @see         javax.swing.JTextField
     * Date         4/5/2021
     * History log  6/10/2013, 4/7/2020
     * </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isValidZip(String input)
    {
        boolean result = true;
        if(input.equals("") || input.equals(null))
            return false;
        String regx =  "^[0-9]{5}(?:-[0-9]{4})?$";     //"^\\p{Lu}\\p{L}*(?:[\\s-]\\p{Lu}\\p{L}*)*$";
        Pattern pat = Pattern.compile(regx,Pattern.CASE_INSENSITIVE);
        Matcher mat = pat.matcher(input);    
        result = mat.matches();
        return result;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       isValidPhone()
     * Description  Validates that JTextField is a valid North American phone
     *              number with the following phone formats:
     *              1234567890: true
     *              123-456-7890: true
     *              123.456.7890: true
     *              123 456 7890: true
     *              (123) 456 7890: true
     *              12345678: false
     *              12-12-111: false
     * @return      boolean
     * @param       fieldValue JTextField
     * @author      <i>Niko Culevski</i>
     * @see         java.util.regex.Matcher
     * @see         java.util.regex.Pattern
     * @see         javax.swing.JTextField
     * Date         4/5/2021
     * History log  6/10/2013, 4/7/2020
     * </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isValidPhone(String fieldValue)
    {
        String regex = "^\\(?([0-9]{3})\\)?[-.\\s]?([0-9]{3})[-.\\s]?([0-9]{4})$";
        Pattern pat = Pattern.compile(regex);
        Matcher mat = pat.matcher(fieldValue);
        return mat.matches();
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       isValidEmail()
     * Description  Validates that JTextField is a valid email with the 
     *              following email formats:
     *              user@domain.com true
     *              user@domain.co.in true
     *              user.name@domain.com true
     *              user?name@domain.co.in true
     *              user'name@domain.co.in true
     * @return      boolean
     * @param       fieldValue JTextField
     * @author      <i>Niko Culevski</i>
     * @see         java.util.regex.Matcher
     * @see         java.util.regex.Pattern
     * @see         javax.swing.JTextField
     * Date         4/5/2021
     * History log  6/10/2013, 4/7/2020
     * </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isValidEmail(String fieldValue)
    {
        String regex = "^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^.-]+@[a-zA-Z0-9.-]+$";
        Pattern pat = Pattern.compile(regex);
        Matcher mat = pat.matcher(fieldValue);
        return mat.matches();
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       isValidURL()
     * Description  Validates that fieldValue is a URL address.
     * @return      true or false boolean
     * @param       fieldValue JTextField
     * @author      <i>Niko Culevski</i>
     * @see         java.util.regex.Matcher
     * @see         java.util.regex.Pattern
     * @see         javax.swing.JTextField
     * Date         4/5/2021
     * History log  6/10/2013, 4/7/2020
     * </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isValidURL(String fieldValue)
    {
        //various other attempts
        //String regex = "\\b(https?|ftp|file)://[-a-zA-Z0-9+&@#/%?=~_|!:,.;]*[-a-zA-Z0-9+&@#/%=~_|]";
        //String regex =  "^(https?:\\/\\/)?(www.)?([a-zA-Z0-9]+).[a-zA-Z0-9]*.[a-z]{3}.?([a-z]+)?$";
        //String regex =  "(?i)^(?:(?:https?|ftp)://)(?:\\S+(?::\\S*)?@)?(?:(?!(?:10|127)(?:\\.\\d{1,3}){3})(?!(?:169\\.254|192\\.168)(?:\\.\\d{1,3}){2})(?!172\\.(?:1[6-9]|2\\d|3[0-1])(?:\\.\\d{1,3}){2})(?:[1-9]\\d?|1\\d\\d|2[01]\\d|22[0-3])(?:\\.(?:1?\\d{1,2}|2[0-4]\\d|25[0-5])){2}(?:\\.(?:[1-9]\\d?|1\\d\\d|2[0-4]\\d|25[0-4]))|(?:(?:[a-z\\u00a1-\\uffff0-9]-*)*[a-z\\u00a1-\\uffff0-9]+)(?:\\.(?:[a-z\\u00a1-\\uffff0-9]-*)*[a-z\\u00a1-\\uffff0-9]+)*(?:\\.(?:[a-z\\u00a1-\\uffff]{2,}))\\.?)(?::\\d{2,5})?(?:[/?#]\\S*)?$";
        //String regex =  "^(https?:\\\\/\\\\/)?(www\\.)?([\\\\w]+\\\\.)+[‌​\\\\w]{2,63}\\\\/?$";
        String regex = "^(https?|ftp|file)://[-a-zA-Z0-9+&@#/%?=~_|!:,.;]*[-a-zA-Z0-9+&@#/%=~_|]";
        Pattern pat = Pattern.compile(regex);
        Matcher mat = pat.matcher(fieldValue);
        return mat.matches();
    }
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       isValidVertexCount
     * Description  Validates that the given string represents a positive 
     *              integer suitable for use as a vertex count by ensuring it 
     *              is non-null, non-empty, numeric, and greater than zero.
     * Date         12/2/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       line the string to validate as a vertex count
     * @return      true if the string is a valid positive integer; false otherwise
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isValidVertexCount(String line) 
    {
        if (line == null || line.trim().isEmpty())
            return false;

        try 
        {
            int n = Integer.parseInt(line.trim());
            return n > 0;
        } 
        catch (NumberFormatException ex) 
        {
            return false;
        }
    }
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       isValidUVW
     * Description  Validates a comma-separated edge triplet by verifying that 
     *              it contains exactly three numeric values representing 
     *              vertices u and v within bounds 0..n-1 and a non-negative 
     *              weight w.
     * Date         12/2/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       triplet the string expected to contain "u,v,w"
     * @param       n       the number of vertices for validating u and v bounds
     * @return      true if the triplet is in valid u,v,w format; false otherwise
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isValidUVW(String triplet, int n) 
    {
        if (triplet == null || triplet.trim().isEmpty())
            return false;

        String[] parts = triplet.trim().split(","); // Split by comma ,

        // three parts per line: u, v, w
        if (parts.length != 3)
            return false;

        try 
        {
            int u = Integer.parseInt(parts[0].trim());
            int v = Integer.parseInt(parts[1].trim());
            double w = Double.parseDouble(parts[2].trim());

            if (u < 0 || u >= n) return false;
            if (v < 0 || v >= n) return false;

            return w >= 0; // no negative weights
        }
        catch (NumberFormatException ex) 
        {
            return false;
        }
    }
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    <pre>
     * Method       isValidEdgeLine
     * Description  Validates an entire edge line by splitting it into 
     *              individual u,v,w triplets separated by '|' and ensuring each 
     *              triplet conforms to valid vertex bounds and non-negative weight 
     *              requirements.
     * Date         12/2/2025
     * History Log  
     * @author      <i>Derek Nguyen</i>
     * @param       line the full line containing one or more "u,v,w" triplets
     * @param       n    the number of vertices for validating vertex bounds
     * @return      true if the line is blank or all triplets are valid; false otherwise
    </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isValidEdgeLine(String line, int n) 
    {
        if (line == null || line.trim().isEmpty())
            return true; // blank lines are valid

        String[] triplets = line.split("\\|");

        for (String t : triplets) 
        {
            if (!isValidUVW(t, n))
                return false;
        }
        return true;
    }
}