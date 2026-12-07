package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171578 Squares in lunar arithmetic in base 6 written in base 10.
 * @author Gregory Morse
 */
public class A171578 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171578() {
    super(6, false, Operation.SQUARE);
  }
}
