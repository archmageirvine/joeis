package irvine.oeis.a369;

import irvine.oeis.OddPrimePairSums;

/**
 * A369251 Numbers that have at least one representation as a sum (p*q + p*r + q*r) with three odd primes p &lt;= q &lt;= r.
 * @author Gregory Morse
 */
public class A369251 extends OddPrimePairSums {

  /** Construct the sequence. */
  public A369251() {
    super(1, 3, 4, true, false);
  }
}
