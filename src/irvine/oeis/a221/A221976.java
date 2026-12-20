package irvine.oeis.a221;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A221976 The number of n X n matrices with zero determinant and with entries a permutation of [1,2,..,n^2].
 * @author Georg Fischer
 */
public class A221976 extends Sequence1 {

  private int mN = 0;
  private int[] mRow;
  private int[] mCol;
  private final int[] mMinor = new int[6];

  private int matches(final int x, final int y, final int z, final int a, final int b, final int c, final int target) {
    final int t = target - a * x;
    return (b * y + c * z == t ? 1 : 0) + (b * z + c * y == t ? 1 : 0);
  }

  private int finish(final int left) {
    // Cofactors of the last row of the 3 X 3 Schur complement.
    final int a = mMinor[1] * mMinor[5] - mMinor[2] * mMinor[4];
    final int b = mMinor[2] * mMinor[3] - mMinor[0] * mMinor[5];
    final int c = mMinor[0] * mMinor[4] - mMinor[1] * mMinor[3];
    final int target = mCol[2] * (a * mRow[0] + b * mRow[1] + c * mRow[2]);
    final int x = Integer.numberOfTrailingZeros(left);
    final int rest = left & (left - 1);
    final int y = Integer.numberOfTrailingZeros(rest);
    final int z = Integer.numberOfTrailingZeros(rest & (rest - 1));
    return matches(x, y, z, a, b, c, target) + matches(y, x, z, a, b, c, target) + matches(z, x, y, a, b, c, target);
  }

  private int interior(final int pos, final int left) {
    // Eliminate column zero using the unit pivot in the top left corner.
    if (mN == 2) {
      return Integer.numberOfTrailingZeros(left) == mCol[0] * mRow[0] ? 1 : 0;
    }
    if (mN == 3 && pos == 3) {
      final int d = Integer.numberOfTrailingZeros(left) - mCol[1] * mRow[1];
      return mMinor[0] * d == mMinor[1] * mMinor[2] ? 1 : 0;
    }
    if (pos == 6) {
      return finish(left);
    }
    final int shift = mCol[pos / (mN - 1)] * mRow[pos % (mN - 1)];
    int count = 0;
    for (int u = left; u != 0; u &= u - 1) {
      mMinor[pos] = Integer.numberOfTrailingZeros(u) - shift;
      count += interior(pos + 1, left ^ Integer.lowestOneBit(u));
    }
    return count;
  }

  private long border(final int pos, final int left) {
    if (pos == 2 * (mN - 1)) {
      return interior(0, left);
    }
    final int[] side = pos < mN - 1 ? mRow : mCol;
    final int k = pos % (mN - 1);
    final int min = k == 0 ? (pos == 0 ? 1 : mRow[0]) : side[k - 1];
    long count = 0;
    for (int u = left & (-2 << min); u != 0; u &= u - 1) {
      side[k] = Integer.numberOfTrailingZeros(u);
      count += border(pos + 1, left ^ Integer.lowestOneBit(u));
    }
    return count;
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ZERO;
    }
    if (mN > 4) {
      throw new UnsupportedOperationException();
    }
    // Sort the first row and column around 1, then choose the transpose
    // with the smaller second entry in the first row. All entries differ.
    mRow = new int[mN - 1];
    mCol = new int[mN - 1];
    return Functions.FACTORIAL.z(mN).square().multiply2().multiply(border(0, (1 << (mN * mN + 1)) - 4));
  }
}
