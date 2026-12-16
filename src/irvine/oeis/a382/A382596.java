package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382596 Decimal expansion of Sum_{p prime} 1/((p - 1)^2*p^3*(p + 1)^2).
 * @author Gregory Morse
 */
public class A382596 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382596() {
    super(0, 2, 3, 2);
  }
}
