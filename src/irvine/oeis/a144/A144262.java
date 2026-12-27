package irvine.oeis.a144;

import irvine.math.predicate.Predicates;
import irvine.oeis.LeastLambdaSequence;

/**
 * A144262 a(n) = smallest k such that k*n is not a Niven (or Harshad) number.
 * @author Gregory Morse
 */
public class A144262 extends LeastLambdaSequence {

  /** Construct the sequence. */
  public A144262() {
    super(1, (n, k) -> !Predicates.HARSHAD.is((long) n * k), 1, ONE);
  }
}
