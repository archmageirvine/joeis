package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382562 Decimal expansion of Sum_{p prime} 1/(p^2*(p + 1)).
 * @author Gregory Morse
 */
public class A382562 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382562() {
    super(0, 0, 2, 1);
  }
}
