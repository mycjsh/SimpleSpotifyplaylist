import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class SpotifyPlaylist 
{
    public static void main(String[] args) 
    {
        Scanner sScanner = new Scanner(System.in);

        ArrayList<String> arrPlaylist = new ArrayList<>();
        Stack<ArrayList<String>> arrUndoStack = new Stack<>();
        Stack<ArrayList<String>> arrRedoStack = new Stack<>();

        while (true) 
        {
            System.out.println("\n--- Spotify Playlist ---");
            System.out.println("1. Add song");
            System.out.println("2. Remove last song");
            System.out.println("3. Undo");
            System.out.println("4. Redo");
            System.out.println("5. View playlist");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");
            
            String sChoice = sScanner.nextLine().trim();

            if (sChoice.equals("1")) 
            {
                System.out.print("Enter song name: ");
                String sSong = sScanner.nextLine().trim();
                if (!sSong.isEmpty()) 
                {
                    arrUndoStack.push(new ArrayList<>(arrPlaylist)); 
                    arrRedoStack.clear();
                    arrPlaylist.add(sSong);
                    System.out.println("Added: " + sSong);
                } 
                else 
                {
                    System.out.println("Song name cannot be empty.");
                }
                } 
                else if (sChoice.equals("2")) 
                { // Remove last song
                if (!arrPlaylist.isEmpty()) 
                {
                    arrUndoStack.push(new ArrayList<>(arrPlaylist)); 
                    arrRedoStack.clear();
                    String sRemovedSong = arrPlaylist.remove(arrPlaylist.size() - 1);
                    System.out.println("Removed: " + sRemovedSong);
                } 
                else 
                {
                    System.out.println("Playlist is empty.");
                }
                } 
                else if (sChoice.equals("3")) 
                { // Undo
                if (!arrUndoStack.isEmpty()) 
                {
                    arrRedoStack.push(new ArrayList<>(arrPlaylist));
                    arrPlaylist = arrUndoStack.pop();
                    System.out.println("Undo successful.");
                } 
                else 
                {
                    System.out.println("Nothing to undo.");
                }
                } 
                else if (sChoice.equals("4")) 
                { // Redo
                if (!arrRedoStack.isEmpty()) 
                {
                    arrUndoStack.push(new ArrayList<>(arrPlaylist));
                    arrPlaylist = arrRedoStack.pop();
                    System.out.println("Redo successful.");
                } 
                else 
                {
                    System.out.println("Nothing to redo.");
                }
                } 
                else if (sChoice.equals("5")) 
                { // View all
                if (arrPlaylist.isEmpty()) 
                {
                    System.out.println("Playlist is empty.");
                } 
                else 
                {
                    System.out.println("Current playlist:");
                    for (int iCurrent = 0; iCurrent < arrPlaylist.size(); iCurrent++) 
                    {
                        System.out.println((iCurrent + 1) + ". " + arrPlaylist.get(iCurrent));
                    }
                }
                } 
                else if (sChoice.equals("6")) 
                { // Exit
                    System.out.println("Goodbye!");
                    break;
                } 
                else    
                {
                    System.out.println("Invalid choice.");
                }
                    System.out.print("Playlist now: ");
                    if (arrPlaylist.isEmpty()) 
                    {
                        System.out.println("(empty)");
                    } 
                    else 
                    {
                    for (int i = 0; i < arrPlaylist.size(); i++) 
                    {
                        System.out.print(arrPlaylist.get(i) + " | ");
                    }
                        System.out.println();
                    }
        }
        sScanner.close();
    }
}
