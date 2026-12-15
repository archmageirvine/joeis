package irvine.oeis.a392;

import irvine.oeis.SpiralKnightGame;

/**
 * A392180
 * @author Gregory Morse
 */
public class A392180 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A392180() {
    super(0, 2, Rule.STANDARD, Output.BALANCE, 0);
  }
}
