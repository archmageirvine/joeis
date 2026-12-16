package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382565 Decimal expansion of Sum_{p prime} 1/((p - 1)^2*(p + 1)).
 * @author Gregory Morse
 */
public class A382565 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382565() {
    super(0, 2, 0, 1);
  }
}
