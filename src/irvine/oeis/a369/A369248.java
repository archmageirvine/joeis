package irvine.oeis.a369;

import irvine.oeis.OddPrimePairSums;

/**
 * A369248 Numbers of the form 12*m+3 for which there is no representation as a sum (p*q + p*r + q*r) with three odd primes p &lt;= q &lt;= r.
 * @author Gregory Morse
 */
public class A369248 extends OddPrimePairSums {

  /** Construct the sequence. */
  public A369248() {
    super(1, 3, 12, false, false);
  }
}
