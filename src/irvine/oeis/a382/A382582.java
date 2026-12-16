package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382582 Decimal expansion of Sum_{p prime} 1/((p - 1)*p^2*(p + 1)).
 * @author Gregory Morse
 */
public class A382582 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382582() {
    super(0, 1, 2, 1);
  }
}
