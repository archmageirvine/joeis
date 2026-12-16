package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396127 Consider the square spiral with its cells numbered starting at 0. Five players take turns and place knights at the smallest unoccupied cell not attacked by an existing knight of a different player. Sequence lists unoccupied squares.
 * @author Gregory Morse
 */
public class A396127 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396127() {
    super(1, 5, Rule.STANDARD, Output.EMPTY, 0);
  }
}
