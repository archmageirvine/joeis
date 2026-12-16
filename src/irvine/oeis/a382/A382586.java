package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382586 Decimal expansion of Sum_{p prime} 1/((p - 1)^2*p^3*(p + 1)).
 * @author Gregory Morse
 */
public class A382586 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382586() {
    super(0, 2, 3, 1);
  }
}
