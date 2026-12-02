package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171460 Squares in lunar arithmetic in base 4 written in base 4.
 * @author Gregory Morse
 */
public class A171460 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171460() {
    super(4, true, Operation.SQUARE);
  }
}
