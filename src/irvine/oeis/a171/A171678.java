package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171678 a(n) = 0+1+2+...+n in lunar arithmetic in base 8 written in base 8.
 * @author Gregory Morse
 */
public class A171678 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171678() {
    super(8, true, Operation.SUM);
  }
}
