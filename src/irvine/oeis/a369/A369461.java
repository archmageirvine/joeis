package irvine.oeis.a369;

import irvine.oeis.OddPrimePairSums;

/**
 * A369461 Number of representations of 12n-5 as a sum (p*q + p*r + q*r) with three odd primes p &lt;= q &lt;= r.
 * @author Gregory Morse
 */
public class A369461 extends OddPrimePairSums {

  /** Construct the sequence. */
  public A369461() {
    super(1, 12, -5);
  }
}
