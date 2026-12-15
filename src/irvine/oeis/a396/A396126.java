package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396126
 * @author Gregory Morse
 */
public class A396126 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396126() {
    super(1, 5, Rule.STANDARD, Output.POSITION, 4);
  }
}
