package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.NeighborDegreeArray.Degree;
import junit.framework.TestCase;

/**
 * Test the degree conditions against direct enumeration of partitions.
 * @author Gregory Morse
 */
public class NeighborDegreeArrayTest extends TestCase {

  private boolean mBalanced;

  private long brute(final int[] a, final int width, final int i, final int used, final boolean unequal, final int mask) {
    if (i < a.length) {
      long count = 0;
      for (int c = 1; c <= Math.min(3, used + 1); ++c) {
        a[i] = c;
        count += brute(a, width, i + 1, Math.max(c, used), unequal, mask);
      }
      return count;
    }
    if (mBalanced) {
      final int[] freq = new int[3];
      for (final int v : a) {
        ++freq[v - 1];
      }
      for (final int n : freq) {
        if (n < a.length / 3 || n > (a.length + 2) / 3) {
          return 0;
        }
      }
    }
    for (int j = 0; j < a.length; ++j) {
      int d = 0;
      for (int k = 0; k < a.length; ++k) {
        if (Math.abs(j / width - k / width) + Math.abs(j % width - k % width) == 1 && (a[j] != a[k]) == unequal) {
          ++d;
        }
      }
      if ((mask & (1 << d)) == 0) {
        return 0;
      }
    }
    return 1;
  }

  public void testSmall() {
    checkSmall();
    mBalanced = true;
    checkSmall();
  }

  private void checkSmall() {
    final int[] masks = {2, 4, 6, 7, 30, 21, 10, 1, 3, 5};
    for (final boolean unequal : new boolean[] {false, true}) {
      for (final Degree degree : Degree.values()) {
        final NeighborDegreeArray array = new NeighborDegreeArray(3, degree, unequal, 1, mBalanced);
        for (int width = 1; width <= 3; ++width) {
          for (int height = 1; height <= 3; ++height) {
            final long count = brute(new int[width * height], width, 0, 0, unequal, masks[degree.ordinal()]);
            assertEquals(Z.valueOf(count), array.matrixElement(height, width));
          }
        }
      }
    }
  }

  public void testScale() {
    assertEquals(Z.FOUR, new NeighborDegreeArray(5, Degree.TWO, true, 2).next());
  }
}
