package irvine.oeis.a360;

import irvine.math.predicate.Predicates;
import irvine.oeis.LeastLambdaSequence;

/**
 * A360942 a(n) is the least k such that k*n is a happy number (A007770).
 * @author Gregory Morse
 */
public class A360942 extends LeastLambdaSequence {

  /** Construct the sequence. */
  public A360942() {
    super(1, (n, k) -> Predicates.HAPPY.is((long) n * k), 1, ONE);
  }
}
