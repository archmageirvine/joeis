package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;

import junit.framework.TestCase;

public class DiagonalPairArrayTest extends TestCase {

  private long brute(final int[] a, final int w, final int q, final int k, final boolean atLeast) {
    if (k == a.length) {
      return 1;
    }
    long count = 0;
    for (int v = 0; v < q; ++v) {
      a[k] = v;
      if (k >= w && k % w != 0) {
        final int main = Math.min(a[k - w - 1], v);
        final int anti = Math.abs(a[k - w] - a[k - 1]);
        if (atLeast ? main < anti : main > anti) {
          continue;
        }
      }
      count += brute(a, w, q, k + 1, atLeast);
    }
    return count;
  }

  public void testDiagonalOrder() {
    for (final boolean atLeast : new boolean[] {false, true}) {
      for (final boolean packed : new boolean[] {false, true}) {
        final BlockConstraintArray array = new BlockConstraintArray(1, 2, 2, 3,
          DiagonalStatistic.MINIMUM, DiagonalStatistic.ABSOLUTE_DIFFERENCE, atLeast, packed);
        for (int h = 2; h <= 3; ++h) {
          for (int w = 2; w <= 3; ++w) {
            assertEquals(Z.valueOf(brute(new int[h * w], w, 3, 0, atLeast)), array.matrixElement(h, w));
          }
        }
      }
    }
  }
}
