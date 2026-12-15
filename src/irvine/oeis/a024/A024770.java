package irvine.oeis.a024;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A024770 Right-truncatable primes: every prefix is prime.
 * @author Sean A. Irvine
 */
public class A024770 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A024770() {
    super(10, false, Output.VALUES);
  }
}
