package irvine.oeis.a239;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A239664 a(n) = 1, a(n+1) = smallest number not occurring earlier, having with a(n) neither a common digit nor a common divisor.
 * @author Gregory Morse
 */
public class A239664 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A239664() {
    super(2);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.SYNDROME.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.GCD.i(k, last) == 1 && (value(k) & value(last)) == 0;
  }
}
