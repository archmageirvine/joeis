package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171169 Primes in lunar arithmetic in base 9 written in base 10.
 * @author Gregory Morse
 */
public class A171169 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171169() {
    super(9, false, Operation.PRIMES);
  }
}
