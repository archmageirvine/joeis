package irvine.oeis.a400;

import irvine.oeis.SpiralKnightGame;

/**
 * A400005
 * @author Gregory Morse
 */
public class A400005 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A400005() {
    super(1, 3, Rule.STANDARD, Output.POSITION, 0);
  }
}
