package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382557 Decimal expansion of Sum_{p prime} 1/((p - 1)^2*p^3).
 * @author Gregory Morse
 */
public class A382557 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382557() {
    super(0, 2, 3, 0);
  }
}
