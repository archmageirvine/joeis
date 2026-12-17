package irvine.oeis.a001;

import irvine.oeis.prime.WieferichPrimes;

/**
 * A001220 Wieferich primes: primes p such that p^2 divides 2^(p-1) - 1.
 * @author Sean A. Irvine
 */
public class A001220 extends WieferichPrimes {

  /** Construct the sequence. */
  public A001220() {
    super(2);
  }
}
