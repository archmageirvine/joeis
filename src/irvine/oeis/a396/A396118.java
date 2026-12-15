package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396118
 * @author Gregory Morse
 */
public class A396118 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396118() {
    super(1, 4, Rule.STANDARD, Output.POSITION, 2);
  }
}
