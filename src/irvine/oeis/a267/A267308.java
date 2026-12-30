package irvine.oeis.a267;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A267308 a(n+1) = the least positive integer not occurring earlier which yields a prime when added to the sum of digits of a(n), starting with a(1) = 1.
 * @author Gregory Morse
 */
public class A267308 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A267308() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Predicates.PRIME.is(k + (long) Functions.DIGIT_SUM.i(last));
  }
}
