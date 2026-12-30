package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A373623 a(n) = n for n &lt;= 3; for n &gt; 3, a(n) is the smallest unused positive number that shares a factor with the most recently appearing even number if a(n-1) is odd, otherwise it shares a factor with the most recently appearing odd number if a(n-1) is even.
 * @author Gregory Morse
 */
public class A373623 extends GreedyAdjacentSequence {

  private final int[] mPrevious = new int[2];

  /** Construct the sequence. */
  public A373623() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    final int parity = last & 1;
    if (n > 3 && Functions.GCD.i(mPrevious[1 - parity], k) == 1) {
      return false;
    }
    mPrevious[parity] = last;
    return true;
  }
}
