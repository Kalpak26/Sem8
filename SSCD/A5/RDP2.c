#include <stdio.h>

char *p;
int err = 0;

// Function declarations
void E();
void E_();

// Match function
void match(char c) {
    if (*p == c) p++;
    else err = 1;
}

// E -> iE'
void E() {
    if (!err) {
        if (*p == 'i') {
            match('i');
            E_();
        } else {
            err = 1;
        }
    }
}

// E' -> +iE' | epsilon
void E_() {
    if (!err && *p == '+') {
        match('+');
        if (*p == 'i') {
            match('i');
            E_();
        } else {
            err = 1;
        }
    }
    // else epsilon (do nothing)
}

int main() {
    char input[100];

    printf("Enter string (e.g., i+i+i): ");
    scanf("%s", input);

    p = input;
    E();

    if (*p == '\0' && !err)
        printf("Result: SUCCESS\n");
    else
        printf("Result: ERROR\n");

    return 0;
}