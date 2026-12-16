package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382580 Decimal expansion of Sum_{p prime} 1/((p - 1)*(p + 1)^3).
 * @author Gregory Morse
 */
public class A382580 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382580() {
    super(0, 1, 0, 3);
  }
}
