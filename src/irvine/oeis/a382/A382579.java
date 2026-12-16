package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382579 Decimal expansion of Sum_{p prime} 1/(p^3*(p + 1)^3).
 * @author Gregory Morse
 */
public class A382579 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382579() {
    super(0, 0, 3, 3);
  }
}
