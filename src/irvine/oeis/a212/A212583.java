package irvine.oeis.a212;

import irvine.oeis.prime.WieferichPrimes;

/**
 * A212583 Primes p such that p^2 divides 6^(p-1) - 1.
 * @author Georg Fischer
 */
public class A212583 extends WieferichPrimes {

  /** Construct the sequence. */
  public A212583() {
    super(6);
  }
}
