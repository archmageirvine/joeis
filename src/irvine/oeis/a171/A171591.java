package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171591 Squares in lunar arithmetic in base 6 written in base 6.
 * @author Gregory Morse
 */
public class A171591 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171591() {
    super(6, true, Operation.SQUARE);
  }
}
