package irvine.oeis.a392;

import irvine.oeis.SpiralKnightGame;

/**
 * A392178
 * @author Gregory Morse
 */
public class A392178 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A392178() {
    super(1, 2, Rule.STANDARD, Output.POSITION, 1);
  }
}
