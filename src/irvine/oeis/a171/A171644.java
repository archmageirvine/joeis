package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171644 Squares in lunar arithmetic in base 8 written in base 8.
 * @author Gregory Morse
 */
public class A171644 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171644() {
    super(8, true, Operation.SQUARE);
  }
}
