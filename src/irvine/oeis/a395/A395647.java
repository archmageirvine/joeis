package irvine.oeis.a395;

import irvine.oeis.SpiralKnightGame;

/**
 * A395647 Consider the square spiral with its cells numbered starting at 0. Three players, Red, Green and Blue, take turns and place knights at the smallest unoccupied cell not attacked by an existing knight of a different color. Sequence lists squares occupied by a Blue knight.
 * @author Gregory Morse
 */
public class A395647 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A395647() {
    super(1, 3, Rule.STANDARD, Output.POSITION, 2);
  }
}
