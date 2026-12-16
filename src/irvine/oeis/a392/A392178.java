package irvine.oeis.a392;

import irvine.oeis.SpiralKnightGame;

/**
 * A392178 Consider the square spiral with its cells numbered starting at 0, as in A308884 and A274641. Two players, Black and Red, take turns. When it is Black's turn, he places a knight at the smallest unoccupied cell not attacked by an existing Red knight, and when it is Red's turn, she places a knight at the smallest unoccupied cell not attacked by an existing Black knight. Sequence lists squares occupied by a Red knight.
 * @author Gregory Morse
 */
public class A392178 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A392178() {
    super(1, 2, Rule.STANDARD, Output.POSITION, 1);
  }
}
