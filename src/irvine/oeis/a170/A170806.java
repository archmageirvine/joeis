package irvine.oeis.a170;

import irvine.oeis.LunarArithmeticSequence;
import irvine.oeis.LunarArithmeticSequence.Operation;

/**
 * A170806 Primes in lunar arithmetic in base 3 written in base 3.
 * @author Gregory Morse
 */
public class A170806 extends LunarArithmeticSequence {

  /** Construct the sequence. */
  public A170806() {
    super(3, true, Operation.PRIMES);
  }
}
