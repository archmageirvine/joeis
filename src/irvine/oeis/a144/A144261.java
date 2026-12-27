package irvine.oeis.a144;

import irvine.math.predicate.Predicates;
import irvine.oeis.LeastLambdaSequence;

/**
 * A144261 a(n) = smallest k such that k*n is a Niven (or Harshad) number.
 * @author Gregory Morse
 */
public class A144261 extends LeastLambdaSequence {

  /** Construct the sequence. */
  public A144261() {
    super(1, (n, k) -> Predicates.HARSHAD.is((long) n * k), 1, ONE);
  }
}
