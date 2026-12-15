package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396168
 * @author Gregory Morse
 */
public class A396168 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396168() {
    super(1, 7, Rule.STANDARD, Output.POSITION, 1);
  }
}
