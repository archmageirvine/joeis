package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396124
 * @author Gregory Morse
 */
public class A396124 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396124() {
    super(1, 5, Rule.STANDARD, Output.POSITION, 2);
  }
}
