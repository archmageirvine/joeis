package irvine.oeis.a258;

import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A258767 With a(1) = 1, a(n) is the smallest number not already in the sequence such that a(n)^2 + a(n-1)^2 is not squarefree.
 * @author Gregory Morse
 */
public class A258767 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A258767() {
    super(7);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return !Predicates.SQUARE_FREE.is((long) k * k + (long) last * last);
  }
}
