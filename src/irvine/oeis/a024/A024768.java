package irvine.oeis.a024;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A024768 Prefix primes in base 8 (written in base 8).
 * @author Sean A. Irvine
 */
public class A024768 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A024768() {
    super(8, false, Output.DIGITS);
  }
}
