package irvine.oeis.a374;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A374631 Number of integer compositions of n whose leaders of weakly increasing runs are identical.
 * @author Gregory Morse
 */
public class A374631 extends Sequence0 {

  private int mN = -1;
  private Z[] mCounts = new Z[0];

  private void build(final int limit) {
    final Z[] tails = new Z[limit + 1];
    Arrays.fill(tails, Z.ZERO);
    tails[0] = Z.ONE;
    mCounts = tails.clone();
    for (int i = limit; i > 0; --i) {
      // Split at every copy of i. Each block starts with i and is
      // followed by a weakly increasing list of parts greater than i.
      final Z[] blocks = new Z[limit - i + 1];
      for (int n = 0; n < blocks.length; ++n) {
        Z sum = tails[n];
        if (n >= i) {
          sum = sum.add(blocks[n - i]);
          for (int j = i + 1; j <= n - i; ++j) {
            sum = sum.add(tails[j].multiply(blocks[n - i - j]));
          }
        }
        blocks[n] = sum;
        mCounts[n + i] = mCounts[n + i].add(sum);
      }
      for (int n = i; n <= limit; ++n) {
        tails[n] = tails[n].add(tails[n - i]);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      build(mN + mN / 5);
    }
    return mCounts[mN];
  }
}
