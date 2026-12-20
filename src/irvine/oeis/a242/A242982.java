package irvine.oeis.a242;

import irvine.oeis.prime.WieferichPrimes;

/**
 * A242982 Primes p such that p^2 divides 20^(p-1) - 1.
 * @author Georg Fischer
 */
public class A242982 extends WieferichPrimes {

  /** Construct the sequence. */
  public A242982() {
    super(20);
  }
}
