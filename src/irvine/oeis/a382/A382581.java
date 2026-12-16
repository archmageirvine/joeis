package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382581 Decimal expansion of Sum_{p prime} 1/((p - 1)^2*(p + 1)^3).
 * @author Gregory Morse
 */
public class A382581 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382581() {
    super(0, 2, 0, 3);
  }
}
