package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382558 Decimal expansion of Sum_{p prime} p/(p - 1)^3.
 * @author Gregory Morse
 */
public class A382558 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382558() {
    super(1, 3, -1, 0);
  }
}
