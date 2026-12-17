package irvine.oeis.base;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class ArmstrongNumbersTest extends TestCase {

  public void testFour() {
    final ArmstrongNumbers digits = new ArmstrongNumbers(4, true);
    final ArmstrongNumbers values = new ArmstrongNumbers(4, false);
    for (int n = 1; n < 256; ++n) {
      final String s = Integer.toString(n, 4);
      int sum = 0;
      for (int k = 0; k < s.length(); ++k) {
        sum += (int) Math.pow(s.charAt(k) - '0', s.length());
      }
      if (sum == n) {
        assertEquals(new Z(s), digits.next());
        assertEquals(Z.valueOf(n), values.next());
      }
    }
    assertNull(digits.next());
    assertNull(values.next());
  }
}
