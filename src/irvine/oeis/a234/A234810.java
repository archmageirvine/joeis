package irvine.oeis.a234;

import irvine.oeis.prime.WieferichPrimes;

/**
 * A234810 Primes p such that p^2 divides 14^(p-1) - 1.
 * @author Georg Fischer
 */
public class A234810 extends WieferichPrimes {

  /** Construct the sequence. */
  public A234810() {
    super(14);
  }
}
