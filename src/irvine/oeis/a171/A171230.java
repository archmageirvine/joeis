package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171230 a(n) = 0+1+2+...+n in lunar arithmetic in base 2 written in base 2.
 * @author Gregory Morse
 */
public class A171230 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171230() {
    super(2, true, Operation.SUM);
  }
}
