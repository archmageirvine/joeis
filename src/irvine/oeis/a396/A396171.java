package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396171
 * @author Gregory Morse
 */
public class A396171 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396171() {
    super(1, 7, Rule.STANDARD, Output.POSITION, 4);
  }
}
