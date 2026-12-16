package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382594 Decimal expansion of Sum_{p prime} 1/((p - 1)^2*p*(p + 1)^2).
 * @author Gregory Morse
 */
public class A382594 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382594() {
    super(0, 2, 1, 2);
  }
}
