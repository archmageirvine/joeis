package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382599 Decimal expansion of Sum_{p prime} 1/((p - 1)^3*p^2*(p + 1)^2).
 * @author Gregory Morse
 */
public class A382599 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382599() {
    super(0, 3, 2, 2);
  }
}
