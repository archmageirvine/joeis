package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Counts Carlitz compositions by the number of descents.
 * @author Gregory Morse
 */
public class CarlitzDescentSequence extends AbstractSequence {

  private final int mFixedDescents;
  private final List<Z[][]> mPrefixes = new ArrayList<>();
  private int mN;
  private int mK = -1;

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param descents number of descents, or -1 for the triangle
   */
  public CarlitzDescentSequence(final int offset, final int descents) {
    super(offset);
    mN = descents < 0 ? 0 : offset - 1;
    mFixedDescents = descents;
    mPrefixes.add(new Z[][] {{Z.ZERO}});
  }

  private Z prefix(final int n, final int k, final int last) {
    final Z[][] row = mPrefixes.get(n);
    return k < 0 || k >= row.length ? Z.ZERO : row[k][Math.min(n, last)];
  }

  private void append(final int n) {
    // A decreasing run with d descents uses at least 3d units of weight.
    final int max = mFixedDescents < 0 ? n / 3 : Math.min(mFixedDescents, n / 3);
    final Z[][] next = new Z[max + 1][n + 1];
    for (int k = 0; k <= max; ++k) {
      Z total = Z.ZERO;
      next[k][0] = Z.ZERO;
      for (int p = 1; p < n; ++p) {
        final int rest = n - p;
        // Append p. Smaller previous parts create no descent; larger
        // previous parts create one; equality is excluded.
        total = total.add(prefix(rest, k, p - 1))
          .add(prefix(rest, k - 1, rest))
          .subtract(prefix(rest, k - 1, p));
        next[k][p] = total;
      }
      next[k][n] = k == 0 ? total.add(1) : total;
    }
    mPrefixes.add(next);
  }

  @Override
  public Z next() {
    if (mFixedDescents >= 0) {
      ++mN;
      mK = mFixedDescents;
    } else if (++mK > mN / 3) {
      ++mN;
      mK = 0;
    }
    if (mN == 0) {
      return mK == 0 ? Z.ONE : Z.ZERO;
    }
    while (mPrefixes.size() <= mN) {
      append(mPrefixes.size());
    }
    return prefix(mN, mK, mN);
  }
}
