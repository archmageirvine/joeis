package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396122 Consider the square spiral with its cells numbered starting at 0. Five players take turns and place knights at the smallest unoccupied cell not attacked by an existing knight of a different player. Sequence lists squares occupied by the first player.
 * @author Gregory Morse
 */
public class A396122 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396122() {
    super(1, 5, Rule.STANDARD, Output.POSITION, 0);
  }
}
