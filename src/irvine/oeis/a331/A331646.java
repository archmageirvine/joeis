package irvine.oeis.a331;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A331646 Number of nonnegative integer matrices with 2 columns and any number of distinct nonzero rows with column sums n.
 * @author Gregory Morse
 */
public class A331646 extends Sequence0 {
  private Z[] mDiagonal = {Z.ONE};
  private int mN = -1;

  private static int maximumRows(final int n) {
    int rows = 0;
    int left = 2 * n;
    // At most j+1 distinct rows have entry sum j.
    for (int j = 1; j <= left; ++j) {
      final int use = Math.min(j + 1, left / j);
      rows += use;
      left -= j * use;
    }
    return rows;
  }

  private static Z[][] zeroMatrix(final int n) {
    final Z[][] matrix = new Z[n + 1][n + 1];
    for (final Z[] row : matrix) {
      Arrays.fill(row, Z.ZERO);
    }
    return matrix;
  }

  private static Z[] count(final int n) {
    final int max = maximumRows(n);
    final Z[][][] ordered = new Z[max + 1][][];
    ordered[0] = zeroMatrix(n);
    ordered[0][0][0] = Z.ONE;
    final Z[] counts = new Z[n + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    final Z[][] prefix = new Z[n + 1][n + 1];
    for (int k = 1; k <= max; ++k) {
      final Z[][] total = zeroMatrix(n);
      ordered[k] = total;
      Z weight = Z.ONE;
      // Newton's identities for k! e_k(x^a y^b), (a,b) != (0,0).
      // The jth power sum is a product of two geometric series minus 1.
      for (int j = 1; j <= k; ++j) {
        final Z[][] source = ordered[k - j];
        for (int a = 0; a <= n; ++a) {
          for (int b = 0; b <= n; ++b) {
            Z value = source[a][b];
            if (a >= j) {
              value = value.add(prefix[a - j][b]);
            }
            if (b >= j) {
              value = value.add(prefix[a][b - j]);
              if (a >= j) {
                value = value.subtract(prefix[a - j][b - j]);
              }
            }
            prefix[a][b] = value;
            final Z contribution = value.subtract(source[a][b]);
            if (!contribution.isZero()) {
              total[a][b] = total[a][b].add(contribution.multiply(weight));
            }
          }
        }
        weight = weight.multiply(j - k);
      }
      for (int a = 1; a <= n; ++a) {
        counts[a] = counts[a].add(total[a][a]);
      }
    }
    return counts;
  }

  @Override
  public Z next() {
    if (++mN >= mDiagonal.length) {
      mDiagonal = count(mN + mN / 4 + 8);
    }
    return mDiagonal[mN];
  }
}
