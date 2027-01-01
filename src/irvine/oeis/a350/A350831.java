package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A350831 a(n) is the least positive integer not listed earlier and not divisible by 10 such that its first digit together with a(n-1)'s last digit can form a prime; a(1) = 1.
 * @author Gregory Morse
 */
public class A350831 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A350831() {
    // Neither 12 nor 21 is prime, but 13 is.
    super(3);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    if (k % 10 == 0) {
      return false;
    }
    final int d = Functions.LEADING_DIGIT.i(k);
    return Predicates.PRIME.is(10 * d + last % 10) || Predicates.PRIME.is(10 * (last % 10) + d);
  }
}
