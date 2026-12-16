package irvine.oeis.a152;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A152441 Decimal expansion of Sum_{primes p} 1/(p^2*(p-1)).
 * @author Gregory Morse
 */
public class A152441 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A152441() {
    super(0, 1, 2, 0);
  }
}
