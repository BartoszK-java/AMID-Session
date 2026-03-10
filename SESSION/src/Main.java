/*

Pokaż okno logowania (JDialog)

Użytkownik wpisuje LOGIN i HASŁO

Po kliknięciu "Zaloguj":
Pobierz login i hasło z pól

Sprawdź dane w bazie danych

JEŚLI dane są poprawne
Utwórz obiekt Session
Session.login = login
Session.role = rola z bazy

Zamknij JDialog

Odśwież główne okno JFrame
Ustaw menu zależnie od roli użytkownika

W PRZECIWNYM RAZIE
Wyświetl komunikat "Niepoprawny login lub hasło"

KONIEC

Dlaczego czasem lepiej użyć setEnabled(false) zamiast setVisible(false)
Bo użytkownik widzi funkcję, ale wie że nie ma do niej uprawnień.

 */