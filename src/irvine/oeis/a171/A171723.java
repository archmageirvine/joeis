package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171723 a(n) = 0+1+2+...+n in lunar arithmetic in base 9 written in base 9.
 * @author Gregory Morse
 */
public class A171723 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171723() {
    super(9, true, Operation.SUM);
  }
}
