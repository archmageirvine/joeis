package irvine.oeis.a369;

import irvine.oeis.OddPrimePairSums;

/**
 * A369462 Number of representations of 12n-1 as a sum (p*q + p*r + q*r) with three odd primes p &lt;= q &lt;= r.
 * @author Gregory Morse
 */
public class A369462 extends OddPrimePairSums {

  /** Construct the sequence. */
  public A369462() {
    super(1, 12, -1);
  }
}
