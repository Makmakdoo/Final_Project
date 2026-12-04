#include <iostream>
#include <iomanip>
#include <cstdlib>
#include <ctime>
#include <string>
using namespace std;

int main() {
    srand((unsigned)time(0));
    
    char playAgain;
    
    do {
        int card1[5][5], card2[5][5];
        bool marked1[5][5] = {false}, marked2[5][5] = {false};
        bool drawn[76] = {false};
        int drawnNumbers[75];
        int drawnCount = 0;
        string line;
    
      cout << "PROJECT NAME: BINGO GAME\n";
      cout << "\nCreated by: Mackenzie Desoloc, Wayne Venice Lomentigar, Natalie Ricafrente, and Ken Batacan\n ";
        
        int pattern = rand() % 6 + 1; // 1-6 patterns
        
     
        cout << "\nPATTERN FOR THIS GAME: ";
        switch(pattern) {
            case 1: cout << "HORIZONTAL LINE \n"; break;
            case 2: cout << "VERTICAL LINE \n"; break;
            case 3: cout << "DIAGONAL LINE\n"; break;
            case 4: cout << "FOUR CORNERS\n"; break;
            case 5: cout << "X PATTERN (BOTH DIAGONALS)\n"; break;
            case 6: cout << "FULL CARD (BLACKOUT) \n"; break;
        }
        cout << endl;

        
        for (int j = 0; j < 5; j++) {
            int min = j * 15 + 1;
            int max = min + 14;
            
            
            for (int i = 0; i < 5; i++) {
                int num;
                bool duplicate;
                do {
                    duplicate = false;
                    num = rand() % (max - min + 1) + min;
                    for (int k = 0; k < i; k++) {
                        if (card1[k][j] == num) {
                            duplicate = true;
                            break;
                        }
                    }
                } while (duplicate);
                card1[i][j] = num;
            }
            
          
            for (int i = 0; i < 5; i++) {
                int num;
                bool duplicate;
                do {
                    duplicate = false;
                    num = rand() % (max - min + 1) + min;
                    for (int k = 0; k < i; k++) {
                        if (card2[k][j] == num) {
                            duplicate = true;
                            break;
                        }
                    }
                } while (duplicate);
                card2[i][j] = num;
            }
        }
        
        marked1[2][2] = marked2[2][2] = true;

        
        
        cout << "\n=== Drawn Numbers ===" << endl;
        cout << "None yet" << endl;
        cout << "=====================\n" << endl;
        
        cout << "    Player 1                         Player 2" << endl;
        cout << " " << endl;
        cout << "  B   I   N   G   O          B   I   N   G   O" << endl;
        cout << "----------------------------------------------------------" << endl;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (i == 2 && j == 2) cout << setw(3) << "*" << " ";
                else cout << setw(3) << card1[i][j] << " ";
            }
            cout << "       ";
            for (int j = 0; j < 5; j++) {
                if (i == 2 && j == 2) cout << setw(3) << "*" << " ";
                else cout << setw(3) << card2[i][j] << " ";
            }
            cout << endl;
        }
        cout << "\nStarting the game...\n";

        
        while (true) {
            cout << "\nPress ENTER to draw next number...";
            getline(cin, line);

            
            int num;
            do {
                num = rand() % 75 + 1;
            } while (drawn[num]);
            drawn[num] = true;
            drawnNumbers[drawnCount++] = num;

            #ifdef _WIN32
                system("cls");
            #else
                system("clear");
            #endif
            cout << "PROJECT NAME: BINGO GAME\n";
            
            cout << "\nCreated by: Mackenzie Desoloc, Wayne Venice Lomentigar, Natalie Ricafrente, and Ken Batacan \n";
            
            cout << "\n*** Number drawn: " << num << " ***\n" << endl;

         
            
            cout << "\nPATTERN: ";
            switch(pattern) {
                case 1: cout << "HORIZONTAL LINE\n"; break;
                case 2: cout << "VERTICAL LINE\n"; break;
                case 3: cout << "DIAGONAL LINE\n"; break;
                case 4: cout << "FOUR CORNERS\n"; break;
                case 5: cout << "X PATTERN\n"; break;
                case 6: cout << "FULL CARD\n"; break;
            }
            cout << endl;
            
            
            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 5; j++) {
                    if (card1[i][j] == num) marked1[i][j] = true;
                    if (card2[i][j] == num) marked2[i][j] = true;
                }
            }

            
            cout << "=== Drawn Numbers ===" << endl;
            for (int i = 0; i < drawnCount; i++) {
                cout << setw(3) << drawnNumbers[i] << " ";
                if ((i + 1) % 15 == 0) cout << endl;
            }
            cout << "\n=====================\n" << endl;

            
            cout << "     Player 1                        Player 2" << endl;
            cout << " " << endl;
            cout << "  B   I   N   G   O          B   I   N   G   O" << endl;
            cout << "----------------------------------------------------------" << endl;
            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 5; j++) {
                    if (i == 2 && j == 2) cout << setw(3) << "*" << " ";
                    else if (marked1[i][j]) cout << setw(3) << "*" << " ";
                    else cout << setw(3) << card1[i][j] << " ";
                }
                cout << "       ";
                for (int j = 0; j < 5; j++) {
                    if (i == 2 && j == 2) cout << setw(3) << "*" << " ";
                    else if (marked2[i][j]) cout << setw(3) << "*" << " ";
                    else cout << setw(3) << card2[i][j] << " ";
                }
                cout << endl;
            }

            
            bool win1 = false, win2 = false;
            
            if (pattern == 1) { 
                for (int i = 0; i < 5; i++) {
                    bool row1 = true, row2 = true;
                    for (int j = 0; j < 5; j++) {
                        if (!marked1[i][j]) row1 = false;
                        if (!marked2[i][j]) row2 = false;
                    }
                    if (row1) win1 = true;
                    if (row2) win2 = true;
                }
            }
            else if (pattern == 2) { 
                for (int j = 0; j < 5; j++) {
                    bool col1 = true, col2 = true;
                    for (int i = 0; i < 5; i++) {
                        if (!marked1[i][j]) col1 = false;
                        if (!marked2[i][j]) col2 = false;
                    }
                    if (col1) win1 = true;
                    if (col2) win2 = true;
                }
            }
            else if (pattern == 3) { 
                bool diag1_1 = true, diag1_2 = true;
                bool diag2_1 = true, diag2_2 = true;
                for (int i = 0; i < 5; i++) {
                    if (!marked1[i][i]) diag1_1 = false;
                    if (!marked1[i][4-i]) diag1_2 = false;
                    if (!marked2[i][i]) diag2_1 = false;
                    if (!marked2[i][4-i]) diag2_2 = false;
                }
                if (diag1_1 || diag1_2) win1 = true;
                if (diag2_1 || diag2_2) win2 = true;
            }
            else if (pattern == 4) { 
                bool corners1 = marked1[0][0] && marked1[0][4] && marked1[4][0] && marked1[4][4];
                bool corners2 = marked2[0][0] && marked2[0][4] && marked2[4][0] && marked2[4][4];
                if (corners1) win1 = true;
                if (corners2) win2 = true;
            }
            else if (pattern == 5) { 
                bool diag1_1 = true, diag1_2 = true;
                bool diag2_1 = true, diag2_2 = true;
                for (int i = 0; i < 5; i++) {
                    if (!marked1[i][i]) diag1_1 = false;
                    if (!marked1[i][4-i]) diag1_2 = false;
                    if (!marked2[i][i]) diag2_1 = false;
                    if (!marked2[i][4-i]) diag2_2 = false;
                }
                if (diag1_1 && diag1_2) win1 = true;
                if (diag2_1 && diag2_2) win2 = true;
            }
            else if (pattern == 6) { 
                bool full1 = true, full2 = true;
                for (int i = 0; i < 5; i++) {
                    for (int j = 0; j < 5; j++) {
                        if (!marked1[i][j]) full1 = false;
                        if (!marked2[i][j]) full2 = false;
                    }
                }
                if (full1) win1 = true;
                if (full2) win2 = true;
            }
            
            if (win1 || win2) {
                cout << "\n*** BINGO! ***\n";
                if (win1 && win2) cout << "It's a TIE!\n";
                else if (win1) cout << "Player 1 WINS!\n";
                else cout << "Player 2 WINS!\n";
                break;
            }
        }
        
        
        bool validInput = false;
        while (!validInput) {
            cout << "\nDo you want to play again? (Y/N): ";
            cin >> playAgain;
            cin.ignore();
            
            if (playAgain == 'Y' || playAgain == 'y' || playAgain == 'N' || playAgain == 'n') {
                validInput = true;
            } else {
                cout << "Invalid input! Please enter Y or N only.\n";
            }
        }
        
    } while (playAgain == 'Y' || playAgain == 'y');
    
    cout << "\nThanks for playing! Goodbye!\n";

    return 0;
}
