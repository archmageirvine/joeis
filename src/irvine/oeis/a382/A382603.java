package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382603 Decimal expansion of Sum_{p prime} 1/((p - 1)*p^3*(p + 1)^3).
 * @author Gregory Morse
 */
public class A382603 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382603() {
    super(0, 1, 3, 3);
  }
}
