package irvine.oeis.a162;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A162192 Triangle read by rows in which row n lists the divisors of n, prime(n), the consecutive composites that are greater than prime(n), and prime (n+1), but row 0 is formed by 1 and 2.
 * @author Gregory Morse
 */
public class A162192 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A162192() {
    super(0, 0, n -> betweenPrimes(n, true));
  }
}
