package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396133 Consider the square spiral with its cells numbered starting at 0. Six players take turns and place knights at the smallest unoccupied cell not attacked by an existing knight of a different player. Sequence lists squares occupied by the fifth player.
 * @author Gregory Morse
 */
public class A396133 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396133() {
    super(1, 6, Rule.STANDARD, Output.POSITION, 4);
  }
}
