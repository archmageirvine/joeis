package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382576 Decimal expansion of Sum_{p prime} p/(p + 1)^3.
 * @author Gregory Morse
 */
public class A382576 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382576() {
    super(0, 0, -1, 3);
  }
}
