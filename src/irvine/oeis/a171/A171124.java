package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171124 Primes in lunar arithmetic in base 5 written in base 5.
 * @author Gregory Morse
 */
public class A171124 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171124() {
    super(5, true, Operation.PRIMES);
  }
}
