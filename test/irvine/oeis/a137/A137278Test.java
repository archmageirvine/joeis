package irvine.oeis.a137;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check garland ideals by enumerating the equivalent ternary words.
 * @author Gregory Morse
 */
public class A137278Test extends TestCase {

  private void words(final int[] counts, final int n, final int last, final int sum) {
    if (n == 0) {
      ++counts[sum];
    } else {
      for (int i = 0; i <= 2; ++i) {
        if (Math.abs(i - last) <= 1) {
          words(counts, n - 1, i, sum + i);
        }
      }
    }
  }

  public void testWords() {
    final A137278 s = new A137278();
    for (int n = 0; n <= 8; ++n) {
      final int[] counts = new int[2 * n + 1];
      words(counts, n, 1, 0);
      for (final int count : counts) {
        assertEquals(Z.valueOf(count), s.next());
      }
    }
  }
}
