package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382587 Decimal expansion of Sum_{p prime} 1/((p - 1)^3*p*(p + 1)) .
 * @author Gregory Morse
 */
public class A382587 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382587() {
    super(0, 3, 1, 1);
  }
}
