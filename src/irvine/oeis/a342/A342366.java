package irvine.oeis.a342;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A342366 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the least positive integer not occurring earlier that shares a factor but not a digit with a(n-1).
 * @author Gregory Morse
 */
public class A342366 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A342366() {
    super(2);
  }

  @Override
  protected int statistic(final int k) {
    int mask = 0;
    for (int j = k; j > 0; j /= 10) {
      mask |= 1 << (j % 10);
    }
    return mask;
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.GCD.i(last, k) > 1 && (value(k) & value(last)) == 0;
  }
}
