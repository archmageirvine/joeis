package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382584 Decimal expansion of Sum_{p prime} 1/((p - 1)^2*p*(p + 1)).
 * @author Gregory Morse
 */
public class A382584 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382584() {
    super(0, 2, 1, 1);
  }
}
