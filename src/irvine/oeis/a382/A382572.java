package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382572 Decimal expansion of Sum_{p prime} 1/((p - 1)^3*p^2).
 * @author Gregory Morse
 */
public class A382572 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382572() {
    super(0, 3, 2, 0);
  }
}
