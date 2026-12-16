package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382566 Decimal expansion of Sum_{p prime} 1/((p - 1)^3*(p + 1)).
 * @author Gregory Morse
 */
public class A382566 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382566() {
    super(0, 3, 0, 1);
  }
}
