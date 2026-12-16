package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382589 Decimal expansion of Sum_{p prime} 1/((p - 1)^3*p^3*(p + 1)).
 * @author Gregory Morse
 */
public class A382589 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382589() {
    super(0, 3, 3, 1);
  }
}
