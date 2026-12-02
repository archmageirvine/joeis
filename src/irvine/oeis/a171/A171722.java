package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171722 a(n) = 0+1+2+...+n in lunar arithmetic in base 9 written in base 10.
 * @author Gregory Morse
 */
public class A171722 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171722() {
    super(9, false, Operation.SUM);
  }
}
