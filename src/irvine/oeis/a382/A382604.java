package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382604 Decimal expansion of Sum_{p prime} 1/((p - 1)^2*p*(p + 1)^3).
 * @author Gregory Morse
 */
public class A382604 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382604() {
    super(0, 2, 1, 3);
  }
}
