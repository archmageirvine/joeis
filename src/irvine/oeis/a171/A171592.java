package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171592 a(n) = 0+1+2+...+n in lunar arithmetic in base 6 written in base 10.
 * @author Gregory Morse
 */
public class A171592 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171592() {
    super(6, false, Operation.SUM);
  }
}
