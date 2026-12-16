package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396185 Consider the square spiral with its cells numbered starting at 0, as in A308884 and A274641. Two players, Black and Red, take turns. When it is Black's turn, he places a knight at the first cell in the spiral that is beyond the last Red knight and is not attacked by any Red knight, and when it is Red's turn, she places a knight at the first cell that is beyond the last Black knight and is not not attacked by any Black knight. Sequence lists squares occupied by Black knights.
 * @author Gregory Morse
 */
public class A396185 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396185() {
    super(0, 2, Rule.FORWARD, Output.POSITION, 0);
  }
}
