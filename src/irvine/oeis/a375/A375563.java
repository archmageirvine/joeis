package irvine.oeis.a375;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A375563 a(1) = 1; for n &gt; 1, a(n) is the smallest unused positive number that shares a factor with a(n-1) if a(n-1) is prime, otherwise a(n) is coprime to a(n-1).
 * @author Gregory Morse
 */
public class A375563 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A375563() {
    super(2);
  }

  @Override
  protected int statistic(final int k) {
    return Predicates.PRIME.is(k) ? 1 : 0;
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return (value(last) == 1) == (Functions.GCD.i(last, k) > 1);
  }
}
