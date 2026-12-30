package irvine.oeis.a284;

import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A284049 a(n) is the smallest positive integer not already in the sequence such that a(n) + a(n-1) is a prime power, with a(1) = 1.
 * @author Gregory Morse
 */
public class A284049 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A284049() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Predicates.PRIME_POWER.is((long) k + last);
  }
}
