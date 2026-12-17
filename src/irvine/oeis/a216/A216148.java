package irvine.oeis.a216;

import irvine.oeis.prime.PrimeSubsequence;

/**
 * A216148 Primes of the form 2*k^k + 1 = A216147(k).
 * @author Georg Fischer
 */
public class A216148 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A216148() {
    super(new A216147().skip());
  }
}
