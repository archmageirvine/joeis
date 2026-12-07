package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171464 a(n) = 0+1+2+...+n in lunar arithmetic in base 4 written in base 10.
 * @author Gregory Morse
 */
public class A171464 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171464() {
    super(4, false, Operation.SUM);
  }
}
