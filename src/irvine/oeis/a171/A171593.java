package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171593 a(n) = 0+1+2+...+n in lunar arithmetic in base 6 written in base 6.
 * @author Gregory Morse
 */
public class A171593 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171593() {
    super(6, true, Operation.SUM);
  }
}
