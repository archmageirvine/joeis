package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396122
 * @author Gregory Morse
 */
public class A396122 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396122() {
    super(1, 5, Rule.STANDARD, Output.POSITION, 0);
  }
}
