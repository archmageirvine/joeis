package irvine.oeis.a343;

import irvine.oeis.cons.PrimeZetaModThree;

/**
 * A343618 Decimal expansion of P_{3,2}(8) = Sum 1/p^8 over primes == 2 (mod 3).
 * @author Gregory Morse
 */
public class A343618 extends PrimeZetaModThree {

  /** Construct the sequence. */
  public A343618() {
    super(8, 2);
  }
}
