package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171572 a(n) = 0+1+2+...+n in lunar arithmetic in base 5 written in base 10.
 * @author Gregory Morse
 */
public class A171572 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171572() {
    super(5, false, Operation.SUM);
  }
}
