package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171438 a(n) = 0+1+2+...+n in lunar arithmetic in base 3 written in base 10.
 * @author Gregory Morse
 */
public class A171438 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171438() {
    super(3, false, Operation.SUM);
  }
}
