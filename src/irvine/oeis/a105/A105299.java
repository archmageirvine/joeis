package irvine.oeis.a105;

import irvine.oeis.a000.A000217;
import irvine.oeis.base.ConsecutiveConcatenation;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A105299 Primes formed by concatenation of 8 consecutive triangular numbers.
 * @author Gregory Morse
 */
public class A105299 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A105299() {
    super(new ConsecutiveConcatenation(1, new A000217().skip(1), 8, false));
  }
}
