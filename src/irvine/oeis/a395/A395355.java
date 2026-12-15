package irvine.oeis.a395;

import irvine.oeis.SpiralKnightGame;

/**
 * A395355
 * @author Gregory Morse
 */
public class A395355 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A395355() {
    super(0, 2, Rule.STANDARD, Output.SIGNED_MOVE, 0);
  }
}
