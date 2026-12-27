package irvine.oeis.a343;

import irvine.oeis.cons.PrimeZetaModThree;

/**
 * A343629 Decimal expansion of the Prime Zeta modulo function P_{3,1}(9) = Sum 1/p^9 over primes p == 1 (mod 3).
 * @author Gregory Morse
 */
public class A343629 extends PrimeZetaModThree {

  /** Construct the sequence. */
  public A343629() {
    super(9, 1);
  }
}
