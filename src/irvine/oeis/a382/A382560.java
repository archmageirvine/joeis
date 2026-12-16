package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382560 Decimal expansion of Sum_{p prime} 1/((p - 1)^3*p).
 * @author Gregory Morse
 */
public class A382560 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382560() {
    super(0, 3, 1, 0);
  }
}
