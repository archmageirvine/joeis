package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382593 Decimal expansion of Sum_{p prime} 1/((p - 1)*p^3*(p + 1)^2).
 * @author Gregory Morse
 */
public class A382593 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382593() {
    super(0, 1, 3, 2);
  }
}
