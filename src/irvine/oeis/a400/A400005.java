package irvine.oeis.a400;

import irvine.oeis.SpiralKnightGame;

/**
 * A400005 Consider the square spiral with its cells numbered starting at 0. Three players, Red, Green and Blue, take turns and place knights at the smallest unoccupied cell not attacked by an existing knight of a different color. Sequence lists squares occupied by a Red knight.
 * @author Gregory Morse
 */
public class A400005 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A400005() {
    super(1, 3, Rule.STANDARD, Output.POSITION, 0);
  }
}
