package irvine.oeis.a105;

import irvine.oeis.a000.A000217;
import irvine.oeis.base.ConsecutiveConcatenation;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A105302 Primes formed by reverse concatenation of 6 consecutive triangular numbers.
 * @author Gregory Morse
 */
public class A105302 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A105302() {
    super(new ConsecutiveConcatenation(1, new A000217().skip(1), 6, true));
  }
}
