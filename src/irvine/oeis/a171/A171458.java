package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171458 Squares in lunar arithmetic in base 4 written in base 10.
 * @author Gregory Morse
 */
public class A171458 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171458() {
    super(4, false, Operation.SQUARE);
  }
}
