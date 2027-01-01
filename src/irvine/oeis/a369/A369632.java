package irvine.oeis.a369;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A369632 Decimal expansion of Sum_{primes p} 1/(p*(p^2 - 1)).
 * @author Gregory Morse
 */
public class A369632 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A369632() {
    super(0, 1, 1, 1);
  }
}
