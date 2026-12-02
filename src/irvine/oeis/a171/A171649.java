package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171649 a(n) = 0+1+2+...+n in lunar arithmetic in base 8 written in base 10.
 * @author Gregory Morse
 */
public class A171649 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171649() {
    super(8, false, Operation.SUM);
  }
}
