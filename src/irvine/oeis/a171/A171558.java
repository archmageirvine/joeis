package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171558 Squares in lunar arithmetic in base 5 written in base 10.
 * @author Gregory Morse
 */
public class A171558 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171558() {
    super(5, false, Operation.SQUARE);
  }
}
