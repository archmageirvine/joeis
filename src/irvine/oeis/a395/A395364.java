package irvine.oeis.a395;

import irvine.oeis.SpiralKnightGame;

/**
 * A395364 Consider the square spiral with its cells numbered starting at 0. Two players, Black and Red, take turns and place knights at the smallest unoccupied cell not attacked by an existing knight of the other color; a(n) = k if the n-th cell has been occupied at the k-th turn, a(n) = 0 otherwise.
 * @author Gregory Morse
 */
public class A395364 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A395364() {
    super(0, 2, Rule.STANDARD, Output.TURN, 0);
  }
}
