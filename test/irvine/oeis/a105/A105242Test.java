package irvine.oeis.a105;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A105242Test extends TestCase {

  public void testContraction() {
    final A105242 seq = new A105242();
    int[] v = {0, 1, 1, 1};
    for (int k = 1; k <= 8; ++k) {
      for (final int value : v) {
        assertEquals(value, seq.next().intValueExact());
      }
      final int[] next = new int[2 * v.length];
      final int half = v.length / 2;
      for (int j = 0; j < half; ++j) {
        next[j] = v[half + j];
        next[half + j] = v[j];
        next[2 * half + j] = v[half + j];
        next[3 * half + j] = v[j] + v[half + j];
      }
      v = next;
    }
  }
}
