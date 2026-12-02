package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171125 Primes in lunar arithmetic in base 6 written in base 10.
 * @author Gregory Morse
 */
public class A171125 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171125() {
    super(6, false, Operation.PRIMES);
  }
}
