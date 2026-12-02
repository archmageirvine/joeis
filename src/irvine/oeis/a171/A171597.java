package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171597 a(n) = 0+1+2+...+n in lunar arithmetic in base 7 written in base 10.
 * @author Gregory Morse
 */
public class A171597 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171597() {
    super(7, false, Operation.SUM);
  }
}
