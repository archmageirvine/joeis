package irvine.oeis.a395;

import irvine.oeis.SpiralKnightGame;

/**
 * A395506 Two players, Black and Red, take turns on a square spiral. When it is Black's turn, he places a knight at the smallest unoccupied cell not attacked by an existing Red knight, and when it is Red's turn, she places a knight at the smallest unoccupied cell not attacked by an existing Black knight. We then consider the cells that are eventually occupied: a(n) tells at which turn the n-th such cell has been occupied.
 * @author Gregory Morse
 */
public class A395506 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A395506() {
    super(1, 2, Rule.STANDARD, Output.OCCUPIED, 0);
  }
}
