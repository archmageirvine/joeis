package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382602 Decimal expansion of Sum_{p prime} 1/((p - 1)*p^2*(p + 1)^3).
 * @author Gregory Morse
 */
public class A382602 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382602() {
    super(0, 1, 2, 3);
  }
}
