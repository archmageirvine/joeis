package irvine.oeis.a105;

import irvine.oeis.a000.A000217;
import irvine.oeis.base.ConsecutiveConcatenation;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A105295 Primes formed by concatenation of 4 consecutive triangular numbers.
 * @author Gregory Morse
 */
public class A105295 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A105295() {
    super(new ConsecutiveConcatenation(1, new A000217().skip(1), 4, false));
  }
}
