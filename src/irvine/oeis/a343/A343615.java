package irvine.oeis.a343;

import irvine.oeis.cons.PrimeZetaModThree;

/**
 * A343615 Decimal expansion of P_{3,2}(5) = Sum 1/p^5 over primes == 2 (mod 3).
 * @author Gregory Morse
 */
public class A343615 extends PrimeZetaModThree {

  /** Construct the sequence. */
  public A343615() {
    super(5, 2);
  }
}
