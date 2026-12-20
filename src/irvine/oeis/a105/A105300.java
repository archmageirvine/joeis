package irvine.oeis.a105;

import irvine.oeis.a000.A000217;
import irvine.oeis.base.ConsecutiveConcatenation;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A105300 Primes formed by reverse concatenation of 8 consecutive triangular numbers.
 * @author Georg Fischer
 */
public class A105300 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A105300() {
    super(new ConsecutiveConcatenation(1, new A000217().skip(1), 8, true));
  }
}
