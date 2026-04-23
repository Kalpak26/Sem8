package A5;

import java.util.*;

public class RDP {
    static String input;
    static int pos = 0;

    static char lookahead() {
        if (pos < input.length())
            return input.charAt(pos);
        return '$'; // end marker
    }

    static void match(char c) {
        if (lookahead() == c) {
            pos++;
        } else {
            error();
        }
    }

    static void error() {
        System.out.println("Invalid String");
        System.exit(0);
    }

    // E → T E'
    static void E() {
        T();
        Eprime();
    }

    // E' → + T E' | ε
    static void Eprime() {
        if (lookahead() == '+') {
            match('+');
            T();
            Eprime();
        }
    }

    // T → F T'
    static void T() {
        F();
        Tprime();
    }

    // T' → * F T' | ε
    static void Tprime() {
        if (lookahead() == '*') {
            match('*');
            F();
            Tprime();
        }
    }

    // F → (E) | id (we use 'i' for id)
    static void F() {
        if (lookahead() == 'i') {
            match('i'); // id
        } else if (lookahead() == '(') {
            match('(');
            E();
            match(')');
        } else {
            error();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        input = sc.next() + "$";

        E();

        if (lookahead() == '$') {
            System.out.println("Valid String");
        } else {
            System.out.println("Invalid String");
        }
    }
}
