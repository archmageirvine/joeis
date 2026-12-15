package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396167
 * @author Gregory Morse
 */
public class A396167 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396167() {
    super(1, 7, Rule.STANDARD, Output.POSITION, 0);
  }
}
