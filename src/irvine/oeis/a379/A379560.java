package irvine.oeis.a379;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A379560 a(1) = 1, a(2) = 4; for n &gt; 2, a(n) is the smallest unused positive nonsquarefree number that shares a factor with a(n-1).
 * @author Gregory Morse
 */
public class A379560 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A379560() {
    super(4);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.MOBIUS.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.GCD.i(last, k) > 1 && value(k) == 0;
  }
}
