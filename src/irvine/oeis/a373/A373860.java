package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A373860 a(n) = n for n &lt;= 4; for n &gt; 4, a(n) is the smallest unused positive number that shares a factor with the most recently appearing even number prior to a(n-1) if a(n-1) is even, otherwise it shares a factor with the most recently appearing odd number prior to a(n-1) if a(n-1) is odd.
 * @author Gregory Morse
 */
public class A373860 extends GreedyAdjacentSequence {

  private final int[] mPrevious = new int[2];

  /** Construct the sequence. */
  public A373860() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    final int parity = last & 1;
    if (n > 4 && Functions.GCD.i(mPrevious[parity], k) == 1) {
      return false;
    }
    mPrevious[parity] = last;
    return true;
  }
}
