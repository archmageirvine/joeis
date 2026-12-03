package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the descent recurrence against literal small compositions.
 * @author Gregory Morse
 */
public class CarlitzDescentTest extends TestCase {

  private static long literal(final int n, final int last, final int descents) {
    if (n == 0) {
      return descents == 0 ? 1 : 0;
    }
    if (descents < 0) {
      return 0;
    }
    long count = 0;
    for (int next = 1; next <= n; ++next) {
      if (next != last) {
        count += literal(n - next, next, next < last ? descents - 1 : descents);
      }
    }
    return count;
  }

  public void testTriangle() {
    final Sequence seq = new CarlitzDescentSequence(0, -1);
    for (int n = 0; n <= 10; ++n) {
      for (int k = 0; k <= n / 3; ++k) {
        assertEquals(Z.valueOf(literal(n, 0, k)), seq.next());
      }
    }
  }

  public void testColumn() {
    final Sequence seq = new CarlitzDescentSequence(9, 3);
    for (int n = 9; n <= 12; ++n) {
      assertEquals(Z.valueOf(literal(n, 0, 3)), seq.next());
    }
  }
}
