package irvine.oeis.a369;

import irvine.oeis.OddPrimePairSums;

/**
 * A369056 Numbers k of the form 4m+3 for which there is no representation as a sum (p*q + p*r + q*r) with three odd primes p &lt;= q &lt;= r.
 * @author Gregory Morse
 */
public class A369056 extends OddPrimePairSums {

  /** Construct the sequence. */
  public A369056() {
    super(1, 3, 4, false, false);
  }
}
