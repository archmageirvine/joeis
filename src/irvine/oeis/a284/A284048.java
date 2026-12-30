package irvine.oeis.a284;

import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A284048 a(n) is the smallest positive integer not already in the sequence such that a(n) + a(n-1) is a proper prime power (A246547), with a(1) = 1.
 * @author Gregory Morse
 */
public class A284048 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A284048() {
    super(3);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Predicates.NONTRIVIAL_PRIME_POWER.is((long) k + last);
  }
}
