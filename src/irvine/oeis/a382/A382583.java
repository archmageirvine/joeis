package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382583 Decimal expansion of Sum_{p prime} 1/((p - 1)*p^3*(p + 1)).
 * @author Gregory Morse
 */
public class A382583 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382583() {
    super(0, 1, 3, 1);
  }
}
