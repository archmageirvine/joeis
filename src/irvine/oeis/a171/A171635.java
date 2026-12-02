package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171635 Squares in lunar arithmetic in base 8 written in base 10.
 * @author Gregory Morse
 */
public class A171635 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171635() {
    super(8, false, Operation.SQUARE);
  }
}
