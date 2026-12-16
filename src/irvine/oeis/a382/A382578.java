package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382578 Decimal expansion of Sum_{p prime} 1/(p^2*(p + 1)^3).
 * @author Gregory Morse
 */
public class A382578 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382578() {
    super(0, 0, 2, 3);
  }
}
