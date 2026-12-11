package irvine.oeis.a213;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for A213863.
 * @author Gregory Morse
 */
public class A213863Test extends TestCase {

  private long brute(final int remaining, final int[] counts) {
    if (remaining == 0) {
      return 1;
    }
    long sum = 0;
    for (int k = 0; k < counts.length; ++k) {
      if (counts[k] < 3) {
        ++counts[k];
        int previous = 3;
        boolean valid = true;
        for (final int count : counts) {
          if (count != 0) {
            valid &= count <= previous;
            previous = count;
          }
        }
        if (valid) {
          sum += brute(remaining - 1, counts);
        }
        --counts[k];
      }
    }
    return sum;
  }

  public void testWords() {
    final A213863 seq = new A213863();
    for (int n = 0; n <= 4; ++n) {
      assertEquals(Z.valueOf(brute(3 * n, new int[n])), seq.next());
    }
  }
}
