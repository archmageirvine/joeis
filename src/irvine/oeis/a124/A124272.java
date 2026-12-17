package irvine.oeis.a124;

import irvine.oeis.prime.PrimeSubsequence;

/**
 * A124272 Primes in A124271, or primes of the form Sum_{i=1..k} (prime(i)^k - 1)/(prime(i) - 1).
 * @author Georg Fischer
 */
public class A124272 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A124272() {
    super(new A124271());
  }
}
