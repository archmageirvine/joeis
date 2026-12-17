package irvine.oeis.a335;

import irvine.oeis.prime.PrimeSubsequence;

/**
 * A335304 Primes k such that k divides sum of k-th twin prime pair.
 * @author Georg Fischer
 */
public class A335304 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A335304() {
    super(new A335303());
  }
}
