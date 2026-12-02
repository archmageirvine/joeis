package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171483 a(n) = 0+1+2+...+n in lunar arithmetic in base 4 written in base 4.
 * @author Gregory Morse
 */
public class A171483 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171483() {
    super(4, true, Operation.SUM);
  }
}
