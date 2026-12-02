package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171573 a(n) = 0+1+2+...+n in lunar arithmetic in base 5 written in base 5.
 * @author Gregory Morse
 */
public class A171573 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171573() {
    super(5, true, Operation.SUM);
  }
}
