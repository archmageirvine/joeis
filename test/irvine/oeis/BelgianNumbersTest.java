package irvine.oeis;

import irvine.oeis.base.BelgianNumbers;
import junit.framework.TestCase;

/**
 * Compare the residue test with repeated digit addition.
 * @author Gregory Morse
 */
public class BelgianNumbersTest extends TestCase {

  public void testStarts() {
    for (int n = 0; n <= 1200; ++n) {
      final String digits = Integer.toString(n);
      int mask = 0;
      for (int k = 0; k <= 9; ++k) {
        int value = k;
        for (int j = 0; value < n; ++j) {
          value += digits.charAt(j % digits.length()) - '0';
        }
        if (value == n) {
          mask |= 1 << k;
        }
      }
      assertEquals(mask, BelgianNumbers.starts(n));
    }
  }
}
