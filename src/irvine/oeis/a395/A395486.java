package irvine.oeis.a395;

import irvine.oeis.SpiralKnightGame;

/**
 * A395486 Consider the square spiral with its cells numbered starting at 0. Two players, Black and Red, take turns. When it is Black's turn, he places a knight at the smallest unoccupied cell not attacked by an existing Red knight, and when it is Red's turn, she places a knight at the smallest unoccupied cell not attacked by an existing Black knight. a(n) = +k if the n-th cell is occupied by the k-th Black knight, a(n) = -k if the n-th cell is occupied by the k-th Red knight, a(n) = 0 otherwise.
 * @author Gregory Morse
 */
public class A395486 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A395486() {
    super(0, 2, Rule.STANDARD, Output.SIGNED_TURN, 0);
  }
}
