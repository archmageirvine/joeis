package irvine.oeis.a128;

import irvine.oeis.prime.WieferichPrimes;

/**
 * A128667 Primes p such that p^2 divides 13^(p-1) - 1.
 * @author Georg Fischer
 */
public class A128667 extends WieferichPrimes {

  /** Construct the sequence. */
  public A128667() {
    super(13);
  }
}
