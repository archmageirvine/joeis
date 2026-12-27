package irvine.oeis.a343;

import irvine.oeis.cons.PrimeZetaModThree;

/**
 * A343616 Decimal expansion of P_{3,2}(6) = Sum 1/p^6 over primes == 2 (mod 3).
 * @author Gregory Morse
 */
public class A343616 extends PrimeZetaModThree {

  /** Construct the sequence. */
  public A343616() {
    super(6, 2);
  }
}
