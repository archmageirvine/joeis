package irvine.oeis.a190;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A190164 Triangle read by rows: T(n,k) is the number of peakless Motzkin paths of length n having a total of k (1,0)-steps at levels 0,2,4,... .
 * @author Gregory Morse
 */
public class A190164 extends Sequence0 {

  private final int mParity;
  private Z[][] mPrev = {};
  private Z[][] mPaths = {{Z.ONE}};
  private int mN = 0;
  private int mK = -1;

  /**
   * Construct the distribution.
   * @param parity parity of the marked levels
   */
  protected A190164(final int parity) {
    mParity = parity;
  }

  /** Construct the sequence. */
  public A190164() {
    this(0);
  }

  private void step() {
    final Z[][] next = new Z[++mN + 1][];
    for (int h = 0; h <= mN; ++h) {
      final Z[] row = new Z[mN - h + 1];
      Arrays.fill(row, Z.ZERO);
      if (h > 0) {
        System.arraycopy(mPaths[h - 1], 0, row, 0, row.length);
      }
      if (h < mN) {
        final int shift = (h & 1) == mParity ? 1 : 0;
        for (int k = 0; k < mPaths[h].length; ++k) {
          row[k + shift] = row[k + shift].add(mPaths[h][k]);
        }
      }
      if (h + 1 < mN) {
        // Exclude the paths ending in an up step immediately followed by a down step.
        for (int k = 0; k < mPaths[h + 1].length; ++k) {
          row[k] = row[k].add(mPaths[h + 1][k]).subtract(mPrev[h][k]);
        }
      }
      next[h] = row;
    }
    mPrev = mPaths;
    mPaths = next;
  }

  @Override
  public Z next() {
    if (++mK > Math.max(0, mN - 2 * mParity)) {
      step();
      mK = 0;
    }
    return mPaths[0][mK];
  }
}
