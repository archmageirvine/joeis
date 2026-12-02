package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171234 Squares in lunar arithmetic in base 3 written in base 10.
 * @author Gregory Morse
 */
public class A171234 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171234() {
    super(3, false, Operation.SQUARE);
  }
}
