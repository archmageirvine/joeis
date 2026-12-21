package irvine.oeis.a105;

import irvine.oeis.a000.A000217;
import irvine.oeis.base.ConsecutiveConcatenation;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A105296 Primes formed by concatenation of 5 consecutive triangular numbers.
 * @author Gregory Morse
 */
public class A105296 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A105296() {
    super(new ConsecutiveConcatenation(1, new A000217().skip(1), 5, false));
  }
}
