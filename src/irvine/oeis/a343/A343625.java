package irvine.oeis.a343;

import irvine.oeis.cons.PrimeZetaModThree;

/**
 * A343625 Decimal expansion of the Prime Zeta modulo function P_{3,1}(5) = Sum 1/p^5 over primes p == 1 (mod 3).
 * @author Gregory Morse
 */
public class A343625 extends PrimeZetaModThree {

  /** Construct the sequence. */
  public A343625() {
    super(5, 1);
  }
}
