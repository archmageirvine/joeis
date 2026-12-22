package irvine.oeis.a369;

import irvine.oeis.OddPrimePairSums;

/**
 * A369464 Numbers for which there is no representation as a sum (p*q + p*r + q*r) with three odd primes p &lt;= q &lt;= r.
 * @author Gregory Morse
 */
public class A369464 extends OddPrimePairSums {

  /** Construct the sequence. */
  public A369464() {
    super(1, 0, 1, false, false);
  }
}
