package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396130
 * @author Gregory Morse
 */
public class A396130 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396130() {
    super(1, 6, Rule.STANDARD, Output.POSITION, 1);
  }
}
