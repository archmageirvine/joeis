package irvine.oeis.a242;

import irvine.oeis.prime.WieferichPrimes;

/**
 * A242741 Primes p such that p^2 divides 15^(p-1) - 1.
 * @author Georg Fischer
 */
public class A242741 extends WieferichPrimes {

  /** Construct the sequence. */
  public A242741() {
    super(15);
  }
}
