package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382561 Decimal expansion of Sum_{p prime} 1/((p - 1)^3*p^3).
 * @author Gregory Morse
 */
public class A382561 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382561() {
    super(0, 3, 3, 0);
  }
}
