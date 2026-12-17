package irvine.oeis.a102;

import irvine.oeis.a023.A023000;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A102170 Primes of the form (7^k-1)/6.
 * @author Georg Fischer
 */
public class A102170 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A102170() {
    super(new A023000());
  }
}
