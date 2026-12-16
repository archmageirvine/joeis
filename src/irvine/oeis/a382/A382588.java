package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382588 Decimal expansion of Sum_{p prime} 1/((p - 1)^3*p^2*(p + 1)).
 * @author Gregory Morse
 */
public class A382588 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382588() {
    super(0, 3, 2, 1);
  }
}
