package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382571 Decimal expansion of Sum_{p prime} 1/((p - 1)*(p + 1)^2).
 * @author Gregory Morse
 */
public class A382571 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382571() {
    super(0, 1, 0, 2);
  }
}
