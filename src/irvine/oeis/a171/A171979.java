package irvine.oeis.a171;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A171979 Number of partitions of n such that smaller parts do not occur more frequently than greater parts.
 * @author Gregory Morse
 */
public class A171979 extends Sequence0 {

  private int mN = -1;
  private final boolean mUnique;
  private Z[] mCounts;

  protected A171979(final boolean unique) {
    mUnique = unique;
    mCounts = new Z[] {unique ? Z.ZERO : Z.ONE};
  }

  /** Construct the sequence. */
  public A171979() {
    this(false);
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      final int size = 2 * mN;
      mCounts = new Z[size];
      Arrays.fill(mCounts, Z.ZERO);
      final Z[] p = new Z[size];
      for (int r = 1; r < size; ++r) {
        Arrays.fill(p, Z.ZERO);
        p[0] = Z.ONE;
        for (int k = 1; k <= (size - 1) / r; ++k) {
          // Largest part k occurs r times; ties are allowed unless the mode is unique.
          final int shift = r * k;
          for (int i = shift; i < size; ++i) {
            mCounts[i] = mCounts[i].add(p[i - shift]);
          }
          final int excluded = mUnique ? shift : shift + k;
          for (int i = k; i < size - shift; ++i) {
            p[i] = p[i].add(p[i - k]);
          }
          for (int i = size - shift - 1; i >= excluded; --i) {
            p[i] = p[i].subtract(p[i - excluded]);
          }
        }
      }
    }
    return mCounts[mN];
  }
}
