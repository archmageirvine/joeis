package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382591 Decimal expansion of Sum_{p prime} 1/((p - 1)*p*(p + 1)^2).
 * @author Gregory Morse
 */
public class A382591 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382591() {
    super(0, 1, 1, 2);
  }
}
