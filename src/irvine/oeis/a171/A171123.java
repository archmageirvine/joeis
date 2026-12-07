package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171123 Primes in lunar arithmetic in base 5 written in base 10.
 * @author Gregory Morse
 */
public class A171123 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171123() {
    super(5, false, Operation.PRIMES);
  }
}
