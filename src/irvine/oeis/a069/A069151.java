package irvine.oeis.a069;

import irvine.oeis.a019.A019518;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A069151 Concatenations of consecutive primes, starting with 2, that are also prime.
 * @author Georg Fischer
 */
public class A069151 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A069151() {
    super(new A019518());
  }
}
