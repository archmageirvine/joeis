package irvine.oeis.a302;

import irvine.math.predicate.Predicates;
import irvine.oeis.LeastLambdaSequence;

/**
 * A302690 a(n) is the smallest integer m such that m*n is a sum of two squares but not one.
 * @author Gregory Morse
 */
public class A302690 extends LeastLambdaSequence {

  /** Construct the sequence. */
  public A302690() {
    super(1, (n, k) -> !Predicates.SQUARE.is((long) n * k) && Predicates.SUM_OF_2_SQUARES.is((long) n * k), 1, ONE);
  }
}
