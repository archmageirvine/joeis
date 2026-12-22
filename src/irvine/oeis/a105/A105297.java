package irvine.oeis.a105;

import irvine.oeis.a000.A000217;
import irvine.oeis.base.ConsecutiveConcatenation;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A105297 Primes formed by concatenation of 6 consecutive triangular numbers.
 * @author Gregory Morse
 */
public class A105297 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A105297() {
    super(new ConsecutiveConcatenation(1, new A000217().skip(1), 6, false));
  }
}
