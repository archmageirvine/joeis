package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382575 Decimal expansion of Sum_{p prime} (p - 1)/(p + 1)^3 .
 * @author Gregory Morse
 */
public class A382575 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382575() {
    super(0, -1, 0, 3);
  }
}
