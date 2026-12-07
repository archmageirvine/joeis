package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171610 a(n) = 0+1+2+...+n in lunar arithmetic in base 7 written in base 7.
 * @author Gregory Morse
 */
public class A171610 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171610() {
    super(7, true, Operation.SUM);
  }
}
