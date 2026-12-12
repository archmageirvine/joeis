package irvine.oeis.base;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Checks the digit diagonal against literal concatenation.
 * @author Gregory Morse
 */
public class NaturalNumberDigitDiagonalTest extends TestCase {

  public void testConcatenation() {
    for (int radix = 2; radix <= 16; ++radix) {
      final StringBuilder digits = new StringBuilder();
      final int[] first = new int[radix];
      int length = 0;
      int k = 1;
      for (int n = 1; n <= 120; ++n) {
        length += n;
        while (digits.length() < length) {
          digits.append(Integer.toString(k++, radix));
        }
        final int d = Character.digit(digits.charAt(length - 1), radix);
        assertEquals(Z.valueOf(d), NaturalNumberDigitDiagonal.digit(n, radix));
        if (first[d] == 0) {
          first[d] = n;
          assertEquals(Z.valueOf(n), NaturalNumberDigitDiagonal.firstPosition(radix, d));
        }
      }
    }
  }
}
