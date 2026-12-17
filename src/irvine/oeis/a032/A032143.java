package irvine.oeis.a032;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A032143 Number of compound rooted windmills with n nodes where any 2 submills extending from the same node are of different sizes.
 * @author Sean A. Irvine
 */
public class A032143 extends CachedSequence {

  /** Construct the sequence. */
  public A032143() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    if (n == 0) {
      return Z.ONE;
    }
    // Choose distinct sizes, then cyclically order the chosen submills.
    int limit = 0;
    while ((limit + 1L) * (limit + 2) / 2 <= n) {
      ++limit;
    }
    final Z[][] ways = new Z[limit + 1][n + 1];
    for (final Z[] row : ways) {
      Arrays.fill(row, Z.ZERO);
    }
    ways[0][0] = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      final Z count = a(k);
      for (int j = Math.min(k, limit); j >= 1; --j) {
        for (int i = k; i <= n; ++i) {
          ways[j][i] = ways[j][i].add(count.multiply(ways[j - 1][i - k]));
        }
      }
    }
    Z sum = Z.ZERO;
    for (int j = 1; j <= limit; ++j) {
      sum = sum.add(Functions.FACTORIAL.z(j - 1).multiply(ways[j][n]));
    }
    return sum;
  }
}
