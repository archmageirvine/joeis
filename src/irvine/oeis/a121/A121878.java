package irvine.oeis.a121;

import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A121878 a(1)=1. a(n) = the smallest positive integer not occurring earlier in the sequence such that a(n-1)+a(n) is squarefree.
 * @author Gregory Morse
 */
public class A121878 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A121878() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Predicates.SQUARE_FREE.is((long) last + k);
  }
}
