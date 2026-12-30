package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A109465 a(1)=1; for n&gt;1, a(n) = smallest positive integer not among the earlier terms of the sequence that is divisible by a different number of distinct primes than a(n-1).
 * @author Gregory Morse
 */
public class A109465 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A109465() {
    super(2);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.OMEGA.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return value(last) != value(k);
  }
}
