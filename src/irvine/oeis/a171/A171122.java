package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171122 Primes in lunar arithmetic in base 4 written in base 4.
 * @author Gregory Morse
 */
public class A171122 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171122() {
    super(4, true, Operation.PRIMES);
  }
}
