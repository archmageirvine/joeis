package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171167 Primes in lunar arithmetic in base 8 written in base 10.
 * @author Gregory Morse
 */
public class A171167 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171167() {
    super(8, false, Operation.PRIMES);
  }
}
