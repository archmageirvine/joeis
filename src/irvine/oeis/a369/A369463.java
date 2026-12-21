package irvine.oeis.a369;

import irvine.oeis.OddPrimePairSums;

/**
 * A369463 Numbers of the form 12*m-1 for which there is no representation as a sum (p*q + p*r + q*r) with three odd primes p &lt;= q &lt;= r.
 * @author Gregory Morse
 */
public class A369463 extends OddPrimePairSums {

  /** Construct the sequence. */
  public A369463() {
    super(1, 11, 12, false, false);
  }
}
