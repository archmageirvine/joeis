package irvine.oeis.a343;

import irvine.oeis.cons.PrimeZetaModThree;

/**
 * A343614 Decimal expansion of P_{3,2}(4) = Sum 1/p^4 over primes == 2 (mod 3).
 * @author Gregory Morse
 */
public class A343614 extends PrimeZetaModThree {

  /** Construct the sequence. */
  public A343614() {
    super(4, 2);
  }
}
