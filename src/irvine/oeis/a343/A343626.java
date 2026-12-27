package irvine.oeis.a343;

import irvine.oeis.cons.PrimeZetaModThree;

/**
 * A343626 Decimal expansion of the Prime Zeta modulo function P_{3,1}(6) = Sum 1/p^6 over primes p == 1 (mod 3).
 * @author Gregory Morse
 */
public class A343626 extends PrimeZetaModThree {

  /** Construct the sequence. */
  public A343626() {
    super(6, 1);
  }
}
