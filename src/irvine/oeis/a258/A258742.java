package irvine.oeis.a258;

import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A258742 With a(1) = 1, a(n) is the smallest positive number not already in the sequence such that a(n)^2 + a(n-1)^2 is not prime.
 * @author Gregory Morse
 */
public class A258742 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A258742() {
    super(3);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return !Predicates.PRIME.is((long) k * k + (long) last * last);
  }
}
