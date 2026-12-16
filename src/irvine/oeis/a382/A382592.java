package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382592 Decimal expansion of Sum_{p prime} 1/((p - 1)*p^2*(p + 1)^2).
 * @author Gregory Morse
 */
public class A382592 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382592() {
    super(0, 1, 2, 2);
  }
}
