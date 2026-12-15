package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396172
 * @author Gregory Morse
 */
public class A396172 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396172() {
    super(1, 7, Rule.STANDARD, Output.POSITION, 5);
  }
}
