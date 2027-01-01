package irvine.oeis.a335;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A335471 Number of compositions of n avoiding the pattern (1,2,1).
 * @author Gregory Morse
 */
public class A335471 extends Sequence0 {

  private final boolean mAscending;
  private int mN = -1;
  private Z[] mCounts = new Z[0];

  protected A335471(final boolean ascending) {
    mAscending = ascending;
  }

  /** Construct the sequence. */
  public A335471() {
    this(false);
  }

  private void build(final int limit) {
    // Insert equal copies of each new size into just one gap among the old parts.
    final Z[][] ways = new Z[limit + 1][];
    for (int n = 0; n <= limit; ++n) {
      ways[n] = new Z[n + 1];
      Arrays.fill(ways[n], Z.ZERO);
    }
    ways[0][0] = Z.ONE;
    final Z[] block = new Z[limit + 1];
    for (int i = 1; i <= limit; ++i) {
      final int m = mAscending ? i : limit + 1 - i;
      Arrays.fill(block, Z.ZERO);
      block[0] = Z.ONE;
      final int max = mAscending ? limit - m + 1 : limit / m;
      for (int k = 1; k <= max; ++k) {
        final int min = mAscending ? k + m - 1 : k * m;
        for (int n = limit; n >= min; --n) {
          // Extend the current block, or start a new one in an old composition.
          final Z add = block[n - m];
          block[n] = ways[n][k].multiply(k + 1).add(add);
          ways[n][k] = ways[n][k].add(add);
        }
        // Old compositions below min can still start a block.
        for (int n = k; n < min && n <= limit - m; ++n) {
          block[n] = ways[n][k].multiply(k + 1);
        }
      }
    }
    mCounts = new Z[limit + 1];
    for (int n = 0; n <= limit; ++n) {
      mCounts[n] = Z.ZERO;
      for (final Z v : ways[n]) {
        mCounts[n] = mCounts[n].add(v);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      build(mN + mN / 2);
    }
    return mCounts[mN];
  }
}
