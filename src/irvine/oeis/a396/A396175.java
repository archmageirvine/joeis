package irvine.oeis.a396;

import irvine.oeis.SpiralKnightGame;

/**
 * A396175
 * @author Gregory Morse
 */
public class A396175 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A396175() {
    super(0, 7, Rule.STANDARD, Output.TURN, 0);
  }
}
