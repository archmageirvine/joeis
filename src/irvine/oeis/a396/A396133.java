package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396133
 * @author Gregory Morse
 */
public class A396133 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396133() {
    super(1, 6, Rule.STANDARD, Output.POSITION, 4);
  }
}
