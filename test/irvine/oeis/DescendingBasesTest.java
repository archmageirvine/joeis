package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the positional and unary representations.
 * @author Gregory Morse
 */
public class DescendingBasesTest extends TestCase {

  private void check(final int offset, final int number, final int firstBase) {
    final Sequence seq = new DescendingBases(offset, number, firstBase);
    assertEquals(offset, seq.getOffset());
    for (int base = firstBase; base >= 2; --base) {
      int value = 0;
      for (final char c : seq.next().toString().toCharArray()) {
        final int digit = c - '0';
        assertTrue(digit >= 0 && digit < base);
        value = value * base + digit;
      }
      assertEquals(number, value);
    }
    assertEquals(new Z("1".repeat(number)), seq.next());
    assertNull(seq.next());
  }

  public void testBases() {
    for (int n = 4; n <= 20; ++n) {
      check(0, n, Math.max(10, n));
    }
    check(1, 100, 14);
  }
}
