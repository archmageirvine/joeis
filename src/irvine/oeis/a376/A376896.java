package irvine.oeis.a376;

import irvine.oeis.prime.WieferichPrimes;

/**
 * A376896 Wieferich prime to base 3/2: primes p such that p^2 divides 3^(p-1) - 2^(p-1).
 * @author Georg Fischer
 */
public class A376896 extends WieferichPrimes {

  /** Construct the sequence. */
  public A376896() {
    super(3, 2, 1, r -> true);
  }
}
