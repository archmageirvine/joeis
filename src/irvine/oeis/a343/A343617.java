package irvine.oeis.a343;

import irvine.oeis.cons.PrimeZetaModThree;

/**
 * A343617 Decimal expansion of P_{3,2}(7) = Sum 1/p^7 over primes == 2 (mod 3).
 * @author Gregory Morse
 */
public class A343617 extends PrimeZetaModThree {

  /** Construct the sequence. */
  public A343617() {
    super(7, 2);
  }
}
