package irvine.oeis.a083;

import irvine.oeis.prime.PrimeSubsequence;

/**
 * A083443 Primes in A083441.
 * @author Georg Fischer
 */
public class A083443 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A083443() {
    super(new A083441());
  }
}
