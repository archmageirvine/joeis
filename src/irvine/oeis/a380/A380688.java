package irvine.oeis.a380;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A380688 Decimal expansion of Sum_{p prime} (p + 1)^3/((p - 1)^2*p^3).
 * @author Gregory Morse
 */
public class A380688 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A380688() {
    super(1, 2, 3, -3);
  }
}
