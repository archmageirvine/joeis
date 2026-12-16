package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382598 Decimal expansion of Sum_{p prime} 1/((p - 1)^3*p*(p + 1)^2).
 * @author Gregory Morse
 */
public class A382598 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382598() {
    super(0, 3, 1, 2);
  }
}
