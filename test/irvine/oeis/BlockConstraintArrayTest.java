package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.BlockConstraintArray.Rule;

import junit.framework.TestCase;

public class BlockConstraintArrayTest extends TestCase {

  private long brute(final int[] a, final int q, final int width, final int k, final Rule rule, final int target) {
    if (k == a.length) {
      return 1;
    }
    long count = 0;
    for (int v = 0; v < q; ++v) {
      a[k] = v;
      if (k >= width && k % width != 0) {
        final int top = a[k - width - 1];
        final int right = a[k - width];
        final int left = a[k - 1];
        if (rule == Rule.NONSINGULAR) {
          if (top * v == left * right) {
            continue;
          }
        } else {
          final int low = Math.min(Math.min(top, v), Math.min(left, right));
          final int high = Math.max(Math.max(top, v), Math.max(left, right));
          if (high - low > target) {
            continue;
          }
        }
      }
      count += brute(a, q, width, k + 1, rule, target);
    }
    return count;
  }

  public void testSmallRectangles() {
    for (final Rule rule : new Rule[] {Rule.RANGE_LE, Rule.NONSINGULAR}) {
      final BlockConstraintArray counter = new BlockConstraintArray(1, 2, 2, 3, rule, false, 1);
      for (int h = 2; h <= 3; ++h) {
        for (int w = 2; w <= 3; ++w) {
          assertEquals(Z.valueOf(brute(new int[h * w], 3, w, 0, rule, 1)), counter.matrixElement(h, w));
        }
      }
    }
  }
}
