package irvine.oeis.a126;

import irvine.oeis.prime.WieferichPrimes;

/**
 * A126432 Double Wieferich primes with q = 5.
 * @author Georg Fischer
 */
public class A126432 extends WieferichPrimes {

  /** Construct the sequence. */
  public A126432() {
    super(5, 1, 25, r -> r * r % 25 == 1 || r * r % 25 == 24);
  }
}
