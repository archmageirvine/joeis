package irvine.oeis.a105;

import irvine.oeis.a000.A000217;
import irvine.oeis.base.ConsecutiveConcatenation;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A105294 Primes formed by concatenation of 3 consecutive triangular numbers.
 * @author Gregory Morse
 */
public class A105294 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A105294() {
    super(new ConsecutiveConcatenation(1, new A000217().skip(1), 3, false));
  }
}
