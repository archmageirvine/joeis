package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382573 Decimal expansion of Sum_{p prime} 1/((p - 1)^3*(p + 1)^2).
 * @author Gregory Morse
 */
public class A382573 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382573() {
    super(0, 3, 0, 2);
  }
}
