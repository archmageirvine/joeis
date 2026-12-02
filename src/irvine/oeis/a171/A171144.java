package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171144 Primes in lunar arithmetic in base 7 written in base 7.
 * @author Gregory Morse
 */
public class A171144 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171144() {
    super(7, true, Operation.PRIMES);
  }
}
