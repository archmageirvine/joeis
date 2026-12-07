package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171717 Squares in lunar arithmetic in base 9 written in base 9.
 * @author Gregory Morse
 */
public class A171717 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171717() {
    super(9, true, Operation.SQUARE);
  }
}
