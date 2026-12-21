package irvine.oeis.a369;

import irvine.oeis.OddPrimePairSums;

/**
 * A369250 Primes for which there is at least one representation as a sum (p*q + p*r + q*r) with three odd primes p &lt;= q &lt;= r.
 * @author Gregory Morse
 */
public class A369250 extends OddPrimePairSums {

  /** Construct the sequence. */
  public A369250() {
    super(1, 3, 4, true, true);
  }
}
