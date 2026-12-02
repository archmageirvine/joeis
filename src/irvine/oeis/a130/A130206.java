package irvine.oeis.a130;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A130206 Primes in lunar arithmetic in base 3 written in base 10.
 * @author Gregory Morse
 */
public class A130206 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A130206() {
    super(3, false, Operation.PRIMES);
  }
}
