package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382552 Decimal expansion of Sum_{p prime} 1/((p - 1)^2*p).
 * @author Gregory Morse
 */
public class A382552 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382552() {
    super(0, 2, 1, 0);
  }
}
