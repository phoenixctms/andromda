package org.andromda.cartridges.java;

import java.util.Date;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.FastDateFormat;

/**
 * Contains utilities used within the WebService cartridge.
 *
 * @author Chad Brandon
 */
public class JavaUtils
{
    /**
     * The namespace delimiter (separates namespaces).
     */
    public static final char NAMESPACE_DELIMITER = '.';

    /**
     * Reverses the <code>packageName</code>.
     *
     * @param packageName the package name to reverse.
     * @return the reversed package name.
     */
    public static String reversePackage(String packageName)
    {
        return StringUtils.reverseDelimited(packageName, NAMESPACE_DELIMITER);
    }

    private static FastDateFormat df = FastDateFormat.getInstance("MM/dd/yyyy HH:mm:ssZ");

    /**
     * Returns the current Date in the specified format.
     *
     * @param format The format for the output date
     * @return the current date in the specified format.
     */
    public static String getDate(String format)
    {
        if (df == null || !format.equals(df.getPattern()))
        {
            df = FastDateFormat.getInstance(format);
        }
        return df.format(new Date());
    }

    /**
     * Returns the current Date in the specified format.
     *
     * @return the current date with the default format .
     */
    public static String getDate()
    {
        return df.format(new Date());
    }

    /**
     * Returns the current JDK version.
     *
     * @return the current JDK version (1.4, 1.5, 1.6, 1.7 etc).
     */
public static String getJDKVersion()
{
    // Default JDK version = 1.6
    String version = "1.6";
    final String classVersion = System.getProperty("java.class.version", "44.0");
    
    if ("67.0".compareTo(classVersion) <= 0)
    {
        version = "23"; // Java 23
    }
    else if ("66.0".compareTo(classVersion) <= 0)
    {
        version = "22"; // Java 22
    }
    else if ("65.0".compareTo(classVersion) <= 0)
    {
        version = "21"; // Java 21
    }
    else if ("64.0".compareTo(classVersion) <= 0)
    {
        version = "20"; // Java 20
    }
    else if ("63.0".compareTo(classVersion) <= 0)
    {
        version = "19"; // Java 19
    }
    else if ("62.0".compareTo(classVersion) <= 0)
    {
        version = "18"; // Java 18
    }
    else if ("61.0".compareTo(classVersion) <= 0)
    {
        version = "17"; // Java 17
    }
    else if ("60.0".compareTo(classVersion) <= 0)
    {
        version = "16"; // Java 16
    }
    else if ("59.0".compareTo(classVersion) <= 0)
    {
        version = "15"; // Java 15
    }
    else if ("58.0".compareTo(classVersion) <= 0)
    {
        version = "14"; // Java 14
    }
    else if ("57.0".compareTo(classVersion) <= 0)
    {
        version = "13"; // Java 13
    }
    else if ("56.0".compareTo(classVersion) <= 0)
    {
        version = "12"; // Java 12
    }
    else if ("55.0".compareTo(classVersion) <= 0)
    {
        version = "11"; // Java 11
    }
    else if ("54.0".compareTo(classVersion) <= 0)
    {
        version = "10"; // Java 10
    }
    else if ("53.0".compareTo(classVersion) <= 0)
    {
        version = "9"; // Java 9
    }
    else if ("52.0".compareTo(classVersion) <= 0)
    {
        version = "1.8"; // Java 8
    }
    else if ("51.0".compareTo(classVersion) <= 0)
    {
        version = "1.7"; // Java 7
    }
    else if ("50.0".compareTo(classVersion) <= 0)
    {
        version = "1.6"; // Java 6
    }
    else if ("49.0".compareTo(classVersion) <= 0)
    {
        version = "1.5"; // Java 5
    }
    else if ("48.0".compareTo(classVersion) <= 0)
    {
        version = "1.4"; // Java 1.4
    }
    else if ("47.0".compareTo(classVersion) <= 0)
    {
        version = "1.3"; // Java 1.3
    }
    else if ("46.0".compareTo(classVersion) <= 0)
    {
        version = "1.2"; // Java 1.2
    }
    else if ("45.0".compareTo(classVersion) <= 0)
    {
        version = "1.1"; // Java 1.1
    }
    
    return version;
}

}
