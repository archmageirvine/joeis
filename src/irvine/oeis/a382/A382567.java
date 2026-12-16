package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382567 Decimal expansion of Sum_{p prime} 1/(p*(p + 1)^2).
 * @author Gregory Morse
 */
public class A382567 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382567() {
    super(0, 0, 1, 2);
  }
}
