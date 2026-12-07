package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a334.A334556;
import irvine.oeis.a334.A334591;
import irvine.oeis.a334.A334592;
import irvine.oeis.a334.A334593;
import irvine.oeis.a334.A334594;
import irvine.oeis.a334.A334595;
import irvine.oeis.a334.A334596;
import junit.framework.TestCase;

/**
 * Independent digit-by-digit checks of XOR triangles and their boundaries.
 * @author Gregory Morse
 */
public class XorTriangleTest extends TestCase {

  public void testRowsAndBoundaries() {
    final Sequence fixed = new A334556();
    final Sequence largest = new A334591();
    final Sequence zeros = new A334592();
    final Sequence ones = new A334593();
    final Sequence table = new A334594();
    final Sequence diagonal = new A334595();
    final Sequence counts = new A334596();
    assertEquals(Z.ZERO, fixed.next());
    int total = 1; // Zero is included at binary length 1.
    for (int n = 1; n < 4096; ++n) {
      final String bits = Integer.toBinaryString(n);
      int one = 0;
      int zero = 0;
      int longest = 0;
      int right = 0;
      int left = 0;
      String row = bits;
      for (int k = 0; !row.isEmpty(); ++k) {
        right = 2 * right + row.charAt(row.length() - 1) - '0';
        left |= (row.charAt(0) - '0') << k;
        int run = 0;
        for (int j = 0; j < row.length(); ++j) {
          if (row.charAt(j) == '0') {
            ++zero;
            longest = Math.max(longest, ++run);
          } else {
            ++one;
            run = 0;
          }
        }
        assertEquals(Z.valueOf(Integer.parseInt(row, 2)), table.next());
        final StringBuilder next = new StringBuilder();
        for (int j = 1; j < row.length(); ++j) {
          next.append(row.charAt(j) == row.charAt(j - 1) ? '0' : '1');
        }
        row = next.toString();
      }
      assertEquals(Z.valueOf(longest), largest.next());
      assertEquals(Z.valueOf(one), ones.next());
      assertEquals(Z.valueOf(zero), zeros.next());
      assertEquals(Z.valueOf(right), diagonal.next());
      if (n == right && n == left) {
        assertEquals(Z.valueOf(n), fixed.next());
        ++total;
      }
      if ((n & (n + 1)) == 0) {
        assertEquals(Z.valueOf(total), counts.next());
        total = 0;
      }
    }
    assertTrue(fixed.next().compareTo(Z.valueOf(4096)) >= 0);
  }
}
