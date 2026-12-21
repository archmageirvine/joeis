package irvine.oeis.a369;

import irvine.oeis.OddPrimePairSums;

/**
 * A369249 Primes of the form 4*m+3 for which there is no representation as a sum (p*q + p*r + q*r) with three odd primes p &lt;= q &lt;= r.
 * @author Gregory Morse
 */
public class A369249 extends OddPrimePairSums {

  /** Construct the sequence. */
  public A369249() {
    super(1, 3, 4, false, true);
  }
}
