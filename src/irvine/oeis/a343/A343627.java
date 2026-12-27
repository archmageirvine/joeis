package irvine.oeis.a343;

import irvine.oeis.cons.PrimeZetaModThree;

/**
 * A343627 Decimal expansion of the Prime Zeta modulo function P_{3,1}(7) = Sum 1/p^7 over primes p == 1 (mod 3).
 * @author Gregory Morse
 */
public class A343627 extends PrimeZetaModThree {

  /** Construct the sequence. */
  public A343627() {
    super(7, 1);
  }
}
