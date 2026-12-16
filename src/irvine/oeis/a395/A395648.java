package irvine.oeis.a395;

import irvine.oeis.SpiralKnightGame;

/**
 * A395648 Consider the square spiral with its cells numbered starting at 0. Three players, Red, Green and Blue, take turns and place knights at the smallest unoccupied cell not attacked by an existing knight of a different color. Sequence lists unoccupied squares.
 * @author Gregory Morse
 */
public class A395648 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A395648() {
    super(1, 3, Rule.STANDARD, Output.EMPTY, 0);
  }
}
