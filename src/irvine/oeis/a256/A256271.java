package irvine.oeis.a256;

import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A256271 a(1) = 1; for n &gt; 1, a(n) is the smallest number not already in the sequence such that a(n)^2 + a(n-1)^2 is squarefree.
 * @author Gregory Morse
 */
public class A256271 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A256271() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Predicates.SQUARE_FREE.is((long) k * k + (long) last * last);
  }
}
