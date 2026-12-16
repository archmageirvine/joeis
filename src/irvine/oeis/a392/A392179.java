package irvine.oeis.a392;

import irvine.oeis.SpiralKnightGame;

/**
 * A392179 In the spiral discussed in A392177 and A392178, squares not occupied by a knight of either color.
 * @author Gregory Morse
 */
public class A392179 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A392179() {
    super(1, 2, Rule.STANDARD, Output.EMPTY, 0);
  }
}
