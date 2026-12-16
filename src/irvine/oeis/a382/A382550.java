package irvine.oeis.a382;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A382550 Decimal expansion of Sum_{p prime} (p + 1)/(p - 1)^3.
 * @author Gregory Morse
 */
public class A382550 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A382550() {
    super(1, 3, 0, -1);
  }
}
