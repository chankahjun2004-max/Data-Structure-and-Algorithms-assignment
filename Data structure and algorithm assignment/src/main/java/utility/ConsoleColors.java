/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utility;

/**
 *
 * @author User
**/

public class ConsoleColors {
    // Reset
    public static final String RESET = "\033[0m"; // Text Reset

    // Bold
    public static final String BOLD = "\033[1m";

    // Regular Colors
    public static final String BLACK = "\033[0;30m";   // BLACK
    public static final String RED = "\033[0;31m";     // RED
    public static final String GREEN = "\033[0;32m";   // GREEN
    public static final String YELLOW = "\033[0;33m";  // YELLOW
    public static final String BLUE = "\033[0;34m";    // BLUE
    public static final String PURPLE = "\033[0;35m";   // PURPLE
    public static final String WHITE = "\033[0;37m";    // WHITE

     // Colors
    public static final String CYAN = "\033[36m";  // Cyan (used for neon-like effect)
    public static final String MAGENTA = "\033[35m"; // Magenta (used for neon-like effect)

    // Background Colors
    public static final String BLACK_BACKGROUND = "\033[40m"; // Black background

    // Combine colors for neon effect
    public static final String NEON_CYAN = CYAN + BOLD;
    public static final String NEON_MAGENTA = MAGENTA + BOLD;
}



