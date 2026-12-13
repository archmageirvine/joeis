package irvine.oeis.base;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the digit unranking against enumerated positive integers.
 * @author Gregory Morse
 */
public class LongestBinaryRunArrayTest extends TestCase {

  public void testNumericOrder() {
    for (int digit = -1; digit <= 1; ++digit) {
      final LongestBinaryRunArray array = new LongestBinaryRunArray(digit, digit == 0 ? 0 : 1);
      final int[] seen = new int[11];
      for (int n = 1; n < 1024; ++n) {
        final String[] runs = Integer.toBinaryString(n).split("(?<=0)(?=1)|(?<=1)(?=0)");
        int max = 0;
        for (final String run : runs) {
          if (digit < 0 || run.charAt(0) == '0' + digit) {
            max = Math.max(max, run.length());
          }
        }
        assertEquals(Z.valueOf(n), array.matrixElement(max, seen[max]++));
      }
    }
  }
}
