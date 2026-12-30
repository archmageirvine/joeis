package irvine.oeis.a187;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A187757 Number of ways to write n=x+y (x,y&gt;0) with 6x-1, 6x+1, 6y+1 and 6y+5 all prime.
 * @author Gregory Morse
 */
public class A187757 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A187757() {
    super(1, x -> x > 0 && Predicates.PRIME.is(6L * x - 1) && Predicates.PRIME.is(6L * x + 1),
      y -> y > 0 && Predicates.PRIME.is(6L * y + 1) && Predicates.PRIME.is(6L * y + 5));
  }
}
