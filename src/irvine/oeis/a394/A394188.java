package irvine.oeis.a394;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A394188 Number of partitions of n such that (number of distinct parts) &lt;= minimal multiplicity of the parts.
 * @author Gregory Morse
 */
public class A394188 extends Sequence0 {

  private final int mExtra;
  private int mN = -1;
  private Z[] mCounts = {Z.ONE};

  protected A394188(final int extra) {
    mExtra = extra;
  }

  /** Construct the sequence. */
  public A394188() {
    this(0);
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      final int size = 2 * mN;
      mCounts = new Z[size];
      Arrays.fill(mCounts, Z.ZERO);
      final Z[] t = new Z[size];
      for (int d = 1; (long) d * (d + 1) * (d + mExtra) / 2 < size; ++d) {
        final Z[][] p = new Z[d + 1][size];
        for (final Z[] row : p) {
          Arrays.fill(row, Z.ZERO);
        }
        p[0][0] = Z.ONE;
        for (int k = 1; k <= (size - 1) / (d + mExtra); ++k) {
          // Include at least d + mExtra copies of the new part k.
          final int shift = k * (d + mExtra);
          for (int j = Math.min(d, k); j > 0; --j) {
            for (int i = shift; i < size; ++i) {
              t[i] = i < shift + k ? p[j - 1][i - shift] : p[j - 1][i - shift].add(t[i - k]);
              p[j][i] = p[j][i].add(t[i]);
            }
          }
        }
        for (int i = 1; i < size; ++i) {
          mCounts[i] = mCounts[i].add(p[d][i]);
        }
      }
    }
    return mCounts[mN];
  }
}
