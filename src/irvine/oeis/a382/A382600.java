package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382600 Decimal expansion of Sum_{p prime} 1/((p - 1)^3*p^3*(p + 1)^2).
 * @author Gregory Morse
 */
public class A382600 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382600() {
    super(0, 3, 3, 2);
  }
}
