package irvine.oeis.a343;

import irvine.oeis.cons.PrimeZetaModThree;

/**
 * A343628 Decimal expansion of the Prime Zeta modulo function P_{3,1}(8) = Sum 1/p^8 over primes p == 1 (mod 3).
 * @author Gregory Morse
 */
public class A343628 extends PrimeZetaModThree {

  /** Construct the sequence. */
  public A343628() {
    super(8, 1);
  }
}
