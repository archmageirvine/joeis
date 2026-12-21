package irvine.oeis.a105;

import irvine.oeis.a000.A000217;
import irvine.oeis.base.ConsecutiveConcatenation;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A105301 Primes formed by reverse concatenation of 7 consecutive triangular numbers.
 * @author Gregory Morse
 */
public class A105301 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A105301() {
    super(new ConsecutiveConcatenation(1, new A000217().skip(1), 7, true));
  }
}
