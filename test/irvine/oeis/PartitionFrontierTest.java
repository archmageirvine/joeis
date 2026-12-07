package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a262.A262495;
import junit.framework.TestCase;

/**
 * Small independent enumerations for restricted partitions.
 * @author Gregory Morse
 */
public class PartitionFrontierTest extends TestCase {

  private static long literal(final int total, final int min, final int max) {
    if (total == 0) {
      return 1;
    }
    long count = 0;
    for (int p = min; p <= Math.min(total, max); ++p) {
      if ((p & 1) == 1) {
        count += literal(total - p, p, max);
      }
    }
    return count;
  }

  public void testBounds() {
    // Zig-zag bounds exercise both sorts of offline queries.
    final BoundedPartSizePartitions upper = new BoundedPartSizePartitions(0, n -> n % 7, p -> (p & 1) == 1, true);
    final BoundedPartSizePartitions lower = new BoundedPartSizePartitions(0, n -> n % 7, p -> (p & 1) == 1, false);
    for (int n = 0; n <= 22; ++n) {
      assertEquals(Z.valueOf(literal(n, 1, n % 7)), upper.next());
      assertEquals(Z.valueOf(literal(n, Math.max(1, n % 7), n)), lower.next());
    }
  }

  public void testBoundary() {
    for (final boolean zero : new boolean[] {false, true}) {
      final PartitionBoundary seq = new PartitionBoundary(zero);
      final int[][] count = new int[13][14];
      for (int mask = 0; mask < 1 << 13; mask += zero ? 1 : 2) {
        int n = 0;
        int k = 0;
        for (int p = 0; p <= 12; ++p) {
          if ((mask & (1 << p)) != 0) {
            n += p;
            if (p == 0 || (mask & (1 << (p - 1))) == 0 || (mask & (1 << (p + 1))) == 0) {
              ++k;
            }
          }
        }
        if (n <= 12) {
          ++count[n][k];
        }
      }
      for (int n = 0; n <= 12; ++n) {
        for (int k = 0; k <= 13; ++k) {
          assertEquals(Z.valueOf(count[n][k]), seq.a(n, k));
        }
      }
    }
  }

  public void testAdjacentSorts() {
    final A262495 seq = new A262495();
    // For total 4, cardinalities 1,2,3,4 have 1,2,1,1 partitions.
    // Proper canonical color words of length 4 include 1212,1213,
    // 1231,1232 and 1234.
    assertEquals(Z.FOUR, seq.a(4, 2));
    assertEquals(Z.FOUR, seq.a(4, 3));
    assertEquals(Z.ONE, seq.a(4, 4));
  }
}
