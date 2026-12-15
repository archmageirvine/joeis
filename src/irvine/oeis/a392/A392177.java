package irvine.oeis.a392;

import irvine.oeis.SpiralKnightGame;

/**
 * A392177
 * @author Gregory Morse
 */
public class A392177 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A392177() {
    super(1, 2, Rule.STANDARD, Output.POSITION, 0);
  }
}
