package irvine.oeis.a176;

import irvine.oeis.prime.PrimeSubsequence;

/**
 * A176825 Primes of the form (k+1)^k mod k^k.
 * @author Georg Fischer
 */
public class A176825 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A176825() {
    super(new A176824());
  }
}
