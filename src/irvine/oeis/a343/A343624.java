package irvine.oeis.a343;

import irvine.oeis.cons.PrimeZetaModThree;

/**
 * A343624 Decimal expansion of the Prime Zeta modulo function P_{3,1}(4) = Sum 1/p^4 over primes p == 1 (mod 3).
 * @author Gregory Morse
 */
public class A343624 extends PrimeZetaModThree {

  /** Construct the sequence. */
  public A343624() {
    super(4, 1);
  }
}
