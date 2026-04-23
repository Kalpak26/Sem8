#include <stdio.h>

char *p;      // Global pointer to track our current character
int err = 0;  // Global error flag

// Function prototypes
void E(); void E_(); void T(); void T_(); void F();

// Match advances the pointer if the character matches
void match(char c) { 
    if (*p == c) p++; 
    else err = 1; 
}

// 1. E -> T E'
void E()  { if(!err) { T(); E_(); } }

// 2. E' -> + T E' | epsilon
void E_() { if(!err && *p == '+') { match('+'); T(); E_(); } }

// 3. T -> F T'
void T()  { if(!err) { F(); T_(); } }

// 4. T' -> * F T' | epsilon
void T_() { if(!err && *p == '*') { match('*'); F(); T_(); } }

// 5. F -> ( E ) | i
void F()  {
    if(err) return;
    if (*p == '(') { match('('); E(); match(')'); }
    else if (*p == 'i') match('i');
    else err = 1;
}

int main() {
    char input[100];
    printf("Enter string (e.g., i+i*i): ");
    scanf("%s", input);
    
    p = input; // Point to the start of the string
    E();       // Start parsing
    
    // If we reached the null terminator '\0' without errors, it's valid
    if (*p == '\0' && !err) printf("Result: SUCCESS\n");
    else printf("Result: ERROR\n");
    
    return 0;
}