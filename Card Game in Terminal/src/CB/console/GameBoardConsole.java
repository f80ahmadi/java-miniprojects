package CB.console;

import CB.Card;

/**
 * Sample Output:
 * ╔══════════════════════════════════════════════╗
 * ║               Cursed Battle                  ║
 * ╠══════════════════════════════════════════════╣
 * ║                                              ║
 * ║  +-------+  +-------+  +-------+  +-------+  ║
 * ║  |   1Q  |  |   1R  |  |   1S  |  |   1T  |  ║
 * ║  |       |  |       |  | EITHN |  |       |  ║
 * ║  |       |  |       |  |   3   |  |       |  ║
 * ║  +-------+  +-------+  +-------+  +-------+  ║
 * ║  +-------+  +-------+  +-------+  +-------+  ║
 * ║  |   2Q  |  |   2R  |  |   2S  |  |   2T  |  ║
 * ║  |       |  |       |  | TRISS |  | VESSE |  ║
 * ║  |       |  |       |  |   1   |  |   9   |  ║
 * ║  +-------+  +-------+  +-------+  +-------+  ║
 * ║                                              ║
 * ╠══════════════════════════════════════════════╣
 * ║                                              ║
 * ║  +-------+  +-------+  +-------+  +-------+  ║
 * ║  |   3Q  |  |   3R  |  |   3S  |  |   3T  |  ║
 * ║  | LAMIA |  | ODRIN |  | EREDN |  |       |  ║
 * ║  |   4   |  |   2   |  |   6   |  |       |  ║
 * ║  +-------+  +-------+  +-------+  +-------+  ║
 * ║  +-------+  +-------+  +-------+  +-------+  ║
 * ║  |   4Q  |  |   4R  |  |   4S  |  |   4T  |  ║
 * ║  |       |  |       |  |       |  |       |  ║
 * ║  |       |  |       |  |       |  |       |  ║
 * ║  +-------+  +-------+  +-------+  +-------+  ║
 * ║                                              ║
 * ╚══════════════════════════════════════════════╝
 */
public class GameBoardConsole {

    private final Card[][] cards;
    public static final String PURPLE = "\033[0;35m";  
	public static final String RESET = "\033[0m"; 

    private final ConsoleCanvas canvas = new ConsoleCanvas(50, 30);
    private final ConsoleCanvas[] cardCanvases = new ConsoleCanvas[16];
    private final String[] cardIndexes = {
            "1Q", "1W", "1E", "1R",
            "2Q", "2W", "2E", "2R",
            "3Q", "3W", "3E", "3R",
            "4Q", "4W", "4E", "4R"
    };

    private final int[][] cardPositions = {
            {5, 4}, {15, 4}, {25, 4}, {35, 4},
            {5, 9}, {15, 9}, {25, 9}, {35, 9},
            {5, 17}, {15, 17}, {25, 17}, {35, 17},
            {5, 22}, {15, 22}, {25, 22}, {35, 22}
    };

    public GameBoardConsole(Card[][] cards) {
        this.cards = cards;
        reDraw();
    }

    private void reDraw() {
        canvas.clear();
        drawBorders();
        drawTitle();
        drawCards();
    }

    private void drawBorders() {

        canvas.drawRect(0, 0, 48, 28, '═', '║', ' ');
        canvas.drawLine(0, 2, 48, 2, '═');
        canvas.drawLine(0, 15, 48, 15, '═');

        canvas.drawChar(0, 0, '╔');
        canvas.drawChar(48, 0, '╗');
        canvas.drawChar(0, 28, '╚');
        canvas.drawChar(48, 28, '╝');

        canvas.drawChar(0, 2, '╠');
        canvas.drawChar(48, 2, '╣');
        canvas.drawChar(0, 15, '╠');
        canvas.drawChar(48, 15, '╣');

    }

    private void drawTitle() {
        canvas.drawString(18, 1, "Cursed Battle");
    }

    private void drawCards() {

        for (int i = 0; i < cardCanvases.length; i++) {

            cardCanvases[i] = new ConsoleCanvas(9, 5);
            cardCanvases[i].drawRect(0, 0, 8, 4, '-', '|', '+');
            cardCanvases[i].drawString(4, 1, cardIndexes[i]);

            // ONLY DYNAMIC PART
            Card card = cards[i / 4][i % 4];
            if (card != null) {
                cardCanvases[i].drawString(2, 2, cards[i / 4][i % 4].getNickname());
                cardCanvases[i].drawString(4, 3, String.valueOf(cards[i / 4][i % 4].getPower()));
            }

            canvas.drawCanvas(cardPositions[i][0], cardPositions[i][1], cardCanvases[i]);

        }

    }

    public void print() {
        reDraw();
        System.out.print(PURPLE + canvas + RESET);
    }

}
