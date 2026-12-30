package irvine.oeis.a187;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A187758 Number of ways to write n=x+y (x,y&gt;0) with 2x-3, 2x+3, 6y+1 and 6y+5 all prime.
 * @author Gregory Morse
 */
public class A187758 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A187758() {
    super(1, x -> x > 0 && Predicates.PRIME.is(2L * x - 3) && Predicates.PRIME.is(2L * x + 3),
      y -> y > 0 && Predicates.PRIME.is(6L * y + 1) && Predicates.PRIME.is(6L * y + 5));
  }
}
