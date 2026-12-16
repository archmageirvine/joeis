package irvine.oeis.a380;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A380689 Decimal expansion of Sum_{p prime} (p + 1)^3/((p - 1)^3*p^2).
 * @author Gregory Morse
 */
public class A380689 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A380689() {
    super(1, 3, 2, -3);
  }
}
