package irvine.oeis.a342;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A342356 a(1) = 1, a(2) = 10; for n &gt; 2, a(n) is the least positive integer not occurring earlier that shares both a factor and a digit with a(n-1).
 * @author Gregory Morse
 */
public class A342356 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A342356() {
    super(10);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.SYNDROME.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return (value(k) & value(last)) != 0 && Functions.GCD.i(last, k) > 1;
  }
}
