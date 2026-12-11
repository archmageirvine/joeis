package irvine.oeis;

import irvine.math.z.Z;

import junit.framework.TestCase;

public class BoundedStressProfileTest extends TestCase {

  private static long literal(final int[] a, final int w, final int q, final int i) {
    if (i == a.length) {
      return 1;
    }
    long count = 0;
    for (int d = 0; d < q; ++d) {
      a[i] = d;
      if (i >= w && i % w != 0 && Math.abs(a[i - w - 1] + d - a[i - w] - a[i - 1]) <= q - 1) {
        continue;
      }
      count += literal(a, w, q, i + 1);
    }
    return count;
  }

  public void testCheckerboardReduction() {
    for (int q = 3; q <= 4; ++q) {
      final BlockSumProfileArray a = q == 3 ? new BlockSumProfileArray(2, 0, 1) : new BlockSumProfileArray(3, 0, 1, 2);
      for (int h = 2; h <= 3; ++h) {
        for (int w = 2; w <= 3; ++w) {
          assertEquals(Z.valueOf(literal(new int[h * w], w, q, 0)).divide2(), a.matrixElement(h, w));
        }
      }
    }
  }

  public void testOneAndZeroSurvivingProfiles() {
    final BlockSumProfileArray zeroOnly = new BlockSumProfileArray(3, 0);
    assertEquals(Z.ONE, zeroOnly.matrixElement(3, 5));
    assertEquals(Z.valueOf(27), zeroOnly.matrixElement(1, 3));
    final BlockSumProfileArray none = new BlockSumProfileArray(3);
    assertEquals(Z.ZERO, none.matrixElement(2, 3));
    assertEquals(Z.valueOf(27), none.matrixElement(1, 3));
  }
}
