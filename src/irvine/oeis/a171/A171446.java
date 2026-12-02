package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171446 a(n) = 0+1+2+...+n in lunar arithmetic in base 3 written in base 3.
 * @author Gregory Morse
 */
public class A171446 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171446() {
    super(3, true, Operation.SUM);
  }
}
