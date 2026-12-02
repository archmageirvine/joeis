package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171017 Primes in lunar arithmetic in base 4 written in base 10.
 * @author Gregory Morse
 */
public class A171017 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171017() {
    super(4, false, Operation.PRIMES);
  }
}
