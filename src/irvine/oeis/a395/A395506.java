package irvine.oeis.a395;

import irvine.oeis.SpiralKnightGame;

/**
 * A395506
 * @author Gregory Morse
 */
public class A395506 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A395506() {
    super(1, 2, Rule.STANDARD, Output.OCCUPIED, 0);
  }
}
