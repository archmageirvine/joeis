package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382577 Decimal expansion of Sum_{p prime} 1/(p*(p + 1)^3).
 * @author Gregory Morse
 */
public class A382577 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382577() {
    super(0, 0, 1, 3);
  }
}
