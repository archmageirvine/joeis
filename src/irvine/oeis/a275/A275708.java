package irvine.oeis.a275;

import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A275708 a(1)=1, a(2)=2; thereafter a(n) is the smallest positive integer not yet used such that a(n)+a(n-1)-a(n-2) is a positive square.
 * @author Gregory Morse
 */
public class A275708 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A275708() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    final long s = (long) k + last - older;
    return s > 0 && Predicates.SQUARE.is(s);
  }
}
