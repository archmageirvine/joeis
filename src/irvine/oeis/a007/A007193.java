package irvine.oeis.a007;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A007193 Number of strict n-node animals on cubic lattice.
 * Based on the algebraic generating function in G. S. Joyce, J. Phys. A: Math. Gen. 22 (1989), L919-L924, Table 1.
 * @author Sean A. Irvine
 */
public class A007193 extends Sequence1 {

  // Coefficients c[i][j] in
  // Sum(c[i][j] * A(y)^i * y^j) = 0.
  private static final int[][] C = {
    {0, 1, 3, 3, 1},
    {-1, 14, 48, 50, 17},
    {-11, 97, 358, 381, 131},
    {-55, 415, 1590, 1715, 595},
    {-165, 1180, 4620, 5040, 1765},
    {-330, 2321, 9207, 10130, 3574},
    {-462, 3247, 12832, 14062, 4939},
    {-462, 3300, 12408, 13002, 4356},
    {-330, 2475, 7920, 6930, 1815},
    {-165, 1375, 2860, 715, -605},
    {-55, 550, 220, -1595, -1210},
    {-11, 143, -219, -988, -616},
    {-1, 18, -59, -198, -121}
  };

  private int mN = 0;

  // mP[i][n] is the coefficient of y^n in A(y)^i.
  private final Z[][] mP = new Z[13][16];

  /** Construct the sequence. */
  public A007193() {
    for (final Z[] row : mP) {
      Arrays.fill(row, Z.ZERO);
    }
    mP[0][0] = Z.ONE;
  }

  private void ensureCapacity(final int n) {
    if (n < mP[0].length) {
      return;
    }
    final int newLength = Math.max(n + 1, 2 * mP[0].length);
    for (int i = 0; i < mP.length; ++i) {
      final int oldLength = mP[i].length;
      mP[i] = Arrays.copyOf(mP[i], newLength);
      Arrays.fill(mP[i], oldLength, newLength, Z.ZERO);
    }
  }

  @Override
  public Z next() {
    ++mN;
    ensureCapacity(mN);

    // Calculate coefficients of A^2, ..., A^12 at y^n.
    // A(0) = 0, so the unknown coefficient a(n) does not contribute to any of these powers.
    for (int i = 2; i <= 12; ++i) {
      Z sum = Z.ZERO;
      for (int k = 1; k < mN; ++k) {
        sum = sum.add(mP[1][k].multiply(mP[i - 1][mN - k]));
      }
      mP[i][mN] = sum;
    }

    // Extract the coefficient of y^n in F(A(y), y), omitting the term -a(n).
    Z sum = Z.ZERO;
    for (int i = 0; i <= 12; ++i) {
      for (int j = 0; j <= 4 && j <= mN; ++j) {
        if (i == 1 && j == 0) {
          continue;
        }
        if (C[i][j] != 0) {
          sum = sum.add(mP[i][mN - j].multiply(C[i][j]));
        }
      }
    }

    // Since the coefficient of a(n) is -1, a(n) = sum.
    mP[1][mN] = sum;
    return sum;
  }
}
