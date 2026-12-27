package irvine.oeis.a162;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A162190 Triangle read by rows in which row n lists the divisors of n, the n-th prime and the consecutive composites that are greater than the n-th prime, with a(0)=1.
 * @author Gregory Morse
 */
public class A162190 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A162190() {
    super(0, 0, n -> betweenPrimes(n, false));
  }
}
