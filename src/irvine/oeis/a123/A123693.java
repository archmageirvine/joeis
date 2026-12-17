package irvine.oeis.a123;

import irvine.oeis.prime.WieferichPrimes;

/**
 * A123693 Primes p such that p^2 divides 7^(p-1) - 1.
 * @author Georg Fischer
 */
public class A123693 extends WieferichPrimes {

  /** Construct the sequence. */
  public A123693() {
    super(7);
  }
}
