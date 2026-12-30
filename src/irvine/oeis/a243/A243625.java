package irvine.oeis.a243;

import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A243625 a(n) is the smallest positive integer not already in the sequence for which a(n)+a(n-1) is a semiprime, with a(1)=1.
 * @author Gregory Morse
 */
public class A243625 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A243625() {
    super(3);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Predicates.SEMIPRIME.is(k + (long) last);
  }
}
