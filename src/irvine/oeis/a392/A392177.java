package irvine.oeis.a392;

import irvine.oeis.SpiralKnightGame;

/**
 * A392177 Consider the square spiral with its cells numbered starting at 0, as in A308884 and A274641. Two players, Black and Red, take turns. When it is Black's turn, he places a knight at the smallest unoccupied cell not attacked by an existing Red knight, and when it is Red's turn, she places a knight at the smallest unoccupied cell not attacked by an existing Black knight. Sequence lists squares occupied by a Black knight.
 * @author Gregory Morse
 */
public class A392177 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A392177() {
    super(1, 2, Rule.STANDARD, Output.POSITION, 0);
  }
}
