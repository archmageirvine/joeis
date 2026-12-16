package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382569 Decimal expansion of Sum_{p prime} 1/(p^3*(p + 1)^2).
 * @author Gregory Morse
 */
public class A382569 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382569() {
    super(0, 0, 3, 2);
  }
}
