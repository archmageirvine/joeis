package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171594 Squares in lunar arithmetic in base 7 written in base 10.
 * @author Gregory Morse
 */
public class A171594 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171594() {
    super(7, false, Operation.SQUARE);
  }
}
