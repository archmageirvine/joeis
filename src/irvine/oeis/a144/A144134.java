package irvine.oeis.a144;

import irvine.oeis.prime.PrimeSubsequence;

/**
 * A144134 Primes of the form GegenbauerC[n,2,3].
 * @author Georg Fischer
 */
public class A144134 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A144134() {
    super(new A144133());
  }
}
