package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test the binary word overlap counts against literal word enumeration.
 * @author Gregory Morse
 */
public class BinaryWordOverlapTest extends TestCase {

  private static long[] literal(final int length, final int pattern, final int bits) {
    final long[] counts = new long[length + 1];
    final int mask = (1 << bits) - 1;
    for (int word = 0; word < 1 << length; ++word) {
      int occurrences = 0;
      for (int i = 0; i + bits <= length; ++i) {
        if (((word >>> i) & mask) == pattern) {
          ++occurrences;
        }
      }
      ++counts[occurrences];
    }
    return counts;
  }

  public void testLiteral() {
    final BinaryWordOverlapCounts counts = new BinaryWordOverlapCounts(-1);
    for (int n = 0; n <= 9; ++n) {
      for (int p = 0; p < 16; ++p) {
        final long[] brute = literal(n, p, Integer.toBinaryString(p).length());
        final Z[] observed = counts.row(n, p);
        assertTrue(observed[observed.length - 1].signum() > 0);
        for (int k = 0; k <= n; ++k) {
          assertEquals(Z.valueOf(brute[k]), k < observed.length ? observed[k] : Z.ZERO);
        }
      }
    }
  }

  public void testUnorderedAvoidance() {
    final BinaryWordOverlapCounts avoid = new BinaryWordOverlapCounts(0);
    for (int n = 9; n >= 0; --n) {
      for (int p = 0; p < 16; ++p) {
        assertEquals(Z.valueOf(literal(n, p, Integer.toBinaryString(p).length())[0]), avoid.count(n, p, 0));
      }
    }
  }

  public void testHistogram() {
    final BinaryWordOverlapCounts counts = new BinaryWordOverlapCounts(-1);
    for (int n = 0; n < 60; ++n) {
      final Z[] row = counts.row(n, n);
      assertEquals(Z.ONE.shiftLeft(n), Arrays.stream(row).reduce(Z.ZERO, Z::add));
      final int left = n - Integer.toBinaryString(n).length();
      Z total = Z.ZERO;
      for (int i = 1; i < row.length; ++i) {
        total = total.add(row[i].multiply(i));
      }
      assertEquals(left < 0 ? Z.ZERO : Z.ONE.shiftLeft(left).multiply(left + 1), total);
    }
  }
}
