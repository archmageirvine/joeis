package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171596 Squares in lunar arithmetic in base 7 written in base 7.
 * @author Gregory Morse
 */
public class A171596 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171596() {
    super(7, true, Operation.SQUARE);
  }
}
