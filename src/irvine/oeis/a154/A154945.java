package irvine.oeis.a154;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A154945 Decimal expansion of Sum_{p} 1/(p^2-1), summed over the primes p = A000040.
 * @author Gregory Morse
 */
public class A154945 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A154945() {
    super(0, 1, 0, 1);
  }
}
