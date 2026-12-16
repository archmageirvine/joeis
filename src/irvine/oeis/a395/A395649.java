package irvine.oeis.a395;

import irvine.oeis.SpiralKnightGame;

/**
 * A395649 Consider the square spiral with its cells numbered starting at 0. Three players, Red, Green and Blue, take turns and place knights at the smallest unoccupied cell not attacked by an existing knight of a different color. a(n) = k if the n-th cell has been occupied at the k-th turn, a(n) = 0 otherwise.
 * @author Gregory Morse
 */
public class A395649 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A395649() {
    super(0, 3, Rule.STANDARD, Output.TURN, 0);
  }
}
