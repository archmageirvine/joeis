package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396173
 * @author Gregory Morse
 */
public class A396173 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396173() {
    super(1, 7, Rule.STANDARD, Output.POSITION, 6);
  }
}
