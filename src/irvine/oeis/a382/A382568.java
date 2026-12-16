package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382568 Decimal expansion of Sum_{p prime} 1/(p^2*(p + 1)^2).
 * @author Gregory Morse
 */
public class A382568 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382568() {
    super(0, 0, 2, 2);
  }
}
