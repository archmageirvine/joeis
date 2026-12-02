package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171133 Primes in lunar arithmetic in base 6 written in base 6.
 * @author Gregory Morse
 */
public class A171133 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171133() {
    super(6, true, Operation.PRIMES);
  }
}
