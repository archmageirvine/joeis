package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382601 Decimal expansion of Sum_{p prime} 1/((p - 1)*p*(p + 1)^3).
 * @author Gregory Morse
 */
public class A382601 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382601() {
    super(0, 1, 1, 3);
  }
}
