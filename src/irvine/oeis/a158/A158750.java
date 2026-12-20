package irvine.oeis.a158;

import irvine.oeis.a000.A000217;
import irvine.oeis.a118.A118385;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A158750 Primes that are the concatenation of the first k triangular numbers for some k.
 * @author Georg Fischer
 */
public class A158750 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A158750() {
    super(new A118385(1, new A000217().skip(1), 10));
  }
}
