package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A373357 a(1) = 1, a(2) = 2, a(3) = 15; for n &gt; 3, a(n) is the smallest unused positive number that is coprime to a(n-1), shares a factor with a(n-2), while omega(a(n)) does not equal omega(a(n-1)) or omega(a(n-2)).
 * @author Gregory Morse
 */
public class A373357 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A373357() {
    super(2);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.OMEGA.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return n == 3 ? k == 15 : Functions.GCD.i(older, k) > 1 && Functions.GCD.i(last, k) == 1 && value(k) != value(last) && value(k) != value(older);
  }
}
