package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396332 Consider the square spiral with its cells numbered starting at 0. Three players, Red, Green and Blue, take turns and place knights at the smallest unoccupied cell not attacked by an opposing knight, where Red is only opposed by Blue, Green by Red and Blue by Green. Sequence lists squares occupied by a Blue knight.
 * @author Gregory Morse
 */
public class A396332 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396332() {
    super(1, 3, Rule.CYCLIC, Output.POSITION, 2);
  }
}
