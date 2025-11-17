package org.jlab.calib.services;


class ANSIColors {
    // Text Effects
    public static final String RESET = "\u001B[0m";
    public static final String BOLD = "\u001B[1m";
    public static final String DIM = "\u001B[2m";
    public static final String ITALIC = "\u001B[3m";
    public static final String UNDERLINE = "\u001B[4m";
    public static final String BLINK = "\u001B[5m";
    public static final String INVERT = "\u001B[7m";
    public static final String INVISIBLE = "\u001B[8m";
    public static final String STRIKE = "\u001B[9m";

    // Regular Colors
    public static final String BLACK = "\u001B[0;30m";
    public static final String RED = "\u001B[0;31m";
    public static final String GREEN = "\u001B[0;32m";
    public static final String YELLOW = "\u001B[0;33m";
    public static final String BLUE = "\u001B[0;34m";
    public static final String PURPLE = "\u001B[0;35m";
    public static final String CYAN = "\u001B[0;36m";
    public static final String WHITE = "\u001B[0;37m";

    static class Bold {
        // Bold
        public static final String BLACK = "\u001B[1;30m";
        public static final String RED = "\u001B[1;31m";
        public static final String GREEN = "\u001B[1;32m";
        public static final String YELLOW = "\u001B[1;33m";
        public static final String BLUE = "\u001B[1;34m";
        public static final String PURPLE = "\u001B[1;35m";
        public static final String CYAN = "\u001B[1;36m";
        public static final String WHITE = "\u001B[1;37m";
    }
    static class Underline {
        // Underline
        public static final String BLACK = "\u001B[4;30m";
        public static final String RED = "\u001B[4;31m";
        public static final String GREEN = "\u001B[4;32m";
        public static final String YELLOW = "\u001B[4;33m";
        public static final String BLUE = "\u001B[4;34m";
        public static final String PURPLE = "\u001B[4;35m";
        public static final String CYAN = "\u001B[4;36m";
        public static final String WHITE = "\u001B[4;37m";
    }
    static class BG {
        // Background
        public static final String BLACK = "\u001B[40m";
        public static final String RED = "\u001B[41m";
        public static final String GREEN = "\u001B[42m";
        public static final String YELLOW = "\u001B[43m";
        public static final String BLUE = "\u001B[44m";
        public static final String PURPLE = "\u001B[45m";
        public static final String CYAN = "\u001B[46m";
        public static final String WHITE = "\u001B[47m";
    }
    static class Bright {
        // High Intensity
        public static final String BLACK = "\u001B[0;90m";
        public static final String RED = "\u001B[0;91m";
        public static final String GREEN = "\u001B[0;92m";
        public static final String YELLOW = "\u001B[0;93m";
        public static final String BLUE = "\u001B[0;94m";
        public static final String PURPLE = "\u001B[0;95m";
        public static final String CYAN = "\u001B[0;96m";
        public static final String WHITE = "\u001B[0;97m";
    }
}
