import board.Board;
import player.Player;
import game.Game;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("First Project -> TicTacToe");
        Board b=new Board(4,'_');
        b.printBoardConfig();

        Player p1=new Player();
        p1.setPlayerNameAndSymbol("abc",'X');
        p1.getPlayerNameAndSymbol();

        Player p2=new Player();
        p2.setPlayerNameAndSymbol("def",'O');
        p2.getPlayerNameAndSymbol();
        
        Game game=new Game(new Player[] {p1,p2},b);
        game.play();
    }
}
