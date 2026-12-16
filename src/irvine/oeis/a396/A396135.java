package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396135 Consider the square spiral with its cells numbered starting at 0. Six players take turns and place knights at the smallest unoccupied cell not attacked by an existing knight of a different player. Sequence lists unoccupied squares.
 * @author Gregory Morse
 */
public class A396135 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396135() {
    super(1, 6, Rule.STANDARD, Output.EMPTY, 0);
  }
}
