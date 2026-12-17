package irvine.oeis.a279;

import irvine.oeis.prime.PrimeSubsequence;

/**
 * A279883 Primes of the form (prime(j)-1)^(prime(j)+1) + 1.
 * @author Georg Fischer
 */
public class A279883 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A279883() {
    super(new A279884());
  }
}
