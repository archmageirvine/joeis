package irvine.oeis.a083;

import irvine.oeis.prime.PrimeSubsequence;

/**
 * A083442 Primes in A083440.
 * @author Georg Fischer
 */
public class A083442 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A083442() {
    super(new A083440());
  }
}
