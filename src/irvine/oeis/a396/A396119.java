package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396119
 * @author Gregory Morse
 */
public class A396119 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396119() {
    super(1, 4, Rule.STANDARD, Output.POSITION, 3);
  }
}
