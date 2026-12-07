package irvine.oeis.a201;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.SignedClusterAvoidanceSequence;

/**
 * A201693 Number of permutations that avoid the consecutive pattern 2413.
 * @author Gregory Morse
 */
public class A201693 extends SignedClusterAvoidanceSequence {

  private final Z[][][] mSums = new Z[3][][];

  private static Z rectangle(final Z[][] sums, final int a, final int b, final int c, final int d) {
    return sums[b][d].subtract(sums[a][d]).subtract(sums[b][c]).add(sums[a][c]);
  }

  @Override
  protected Z signedWeight(final int n) {
    if (n < 4) {
      return Z.ZERO;
    }
    final Z[][] pair = mSums[(n - 2) % mSums.length];
    final Z[][] single = mSums[(n - 3) % mSums.length];
    final Z[][] sums = new Z[n + 1][n + 1];
    Arrays.fill(sums[0], Z.ZERO);
    for (int r = 0; r < n; ++r) {
      Z row = Z.ZERO;
      sums[r + 1][0] = Z.ZERO;
      for (int s = 0; s < n; ++s) {
        if (n == 4 && r == 0 && s == 2) {
          row = Z.NEG_ONE;
        } else if (r + 2 <= s && s < n - 1) {
          // For a two-letter overlap the old last ranks a,b satisfy
          // r <= a <= s-2 and s-1 <= b. A one-letter overlap fixes only b;
          // there are n-1-s places to insert the remaining fresh label.
          if (pair != null) {
            row = row.subtract(rectangle(pair, r, s - 1, s - 1, n - 2));
          }
          if (single != null) {
            row = row.subtract(rectangle(single, 0, n - 3, r, s - 1).multiply(n - 1 - s));
          }
        }
        sums[r + 1][s + 1] = sums[r][s + 1].add(row);
      }
    }
    mSums[n % mSums.length] = sums;
    return sums[n][n];
  }
}
