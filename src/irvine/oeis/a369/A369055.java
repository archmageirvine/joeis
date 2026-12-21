package irvine.oeis.a369;

import irvine.oeis.OddPrimePairSums;

/**
 * A369055 Number of representations of 4n-1 as a sum (p*q + p*r + q*r) with three odd primes p &lt;= q &lt;= r.
 * @author Gregory Morse
 */
public class A369055 extends OddPrimePairSums {

  /** Construct the sequence. */
  public A369055() {
    super(1, 4, -1);
  }
}
