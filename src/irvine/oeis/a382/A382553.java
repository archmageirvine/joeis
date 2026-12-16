package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382553 Decimal expansion of Sum_{p prime} 1/((p - 1)^2*p^2).
 * @author Gregory Morse
 */
public class A382553 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382553() {
    super(0, 2, 2, 0);
  }
}
