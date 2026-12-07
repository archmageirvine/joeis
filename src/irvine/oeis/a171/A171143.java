package irvine.oeis.a171;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A171143 Primes in lunar arithmetic in base 7 written in base 10.
 * @author Gregory Morse
 */
public class A171143 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A171143() {
    super(7, false, Operation.PRIMES);
  }
}
