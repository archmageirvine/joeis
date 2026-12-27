package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.ColoredCompositionCounts;
import irvine.oeis.ColoredCompositionCounts.Colors;
import irvine.oeis.Sequence0;

/**
 * A327584 Number T(n,k) of colored compositions of n using all colors of a k-set such that all parts have different color patterns and the patterns for parts i have i distinct colors in increasing order; triangle T(n,k), k&gt;=0, k&lt;=n&lt;=k*2^(k-1), read by columns.
 * @author Gregory Morse
 */
public class A327584 extends Sequence0 {

  private final ColoredCompositionCounts mCounts = new ColoredCompositionCounts(Colors.STRICT, false);
  private int mN = -1;
  private int mK = 0;
  private Z mLast = Z.ZERO;

  @Override
  public Z next() {
    if (mLast.compareTo(++mN) < 0) {
      mN = ++mK;
      mLast = ColoredCompositionCounts.columnEnd(mK);
    }
    return mCounts.get(mN, mK);
  }
}
