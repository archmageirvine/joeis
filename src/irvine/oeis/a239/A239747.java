package irvine.oeis.a239;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A239747 Super-prime leaders: right-truncatable primes p with property that appending any single decimal digit to p does not produce a prime.
 * @author Georg Fischer
 */
public class A239747 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A239747() {
    super(10, false, Output.LEAVES);
  }
}
