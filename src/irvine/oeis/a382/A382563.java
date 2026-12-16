package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382563 Decimal expansion of Sum_{p prime} 1/(p^3*(p + 1)).
 * @author Gregory Morse
 */
public class A382563 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382563() {
    super(0, 0, 3, 1);
  }
}
