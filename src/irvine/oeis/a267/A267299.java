package irvine.oeis.a267;

import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A267299 a(n+1) = least positive integer not occurring earlier which yields a prime when added to the last digit of a(n); a(1) = 1.
 * @author Gregory Morse
 */
public class A267299 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A267299() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Predicates.PRIME.is(k + (long) (last % 10));
  }
}
