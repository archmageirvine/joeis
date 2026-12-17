package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test mean letters against direct enumeration.
 * @author Gregory Morse
 */
public class MeanLetterWindowsTest extends TestCase {

  private boolean valid(final int[] a, final int w) {
    for (int i = w; i <= a.length; ++i) {
      int sum = 0;
      for (int j = i - w; j < i; ++j) {
        sum += a[j];
      }
      boolean found = false;
      for (int j = i - w; j < i; ++j) {
        found |= w * a[j] == sum;
      }
      if (!found) {
        return false;
      }
    }
    return true;
  }

  public void testSmall() {
    for (int w = 3; w <= 7; ++w) {
      final Sequence seq = new MeanLetterWindows(w, 3);
      final int[] a = new int[w + 2];
      for (int base = 2; base <= 4; ++base) {
        int count = 0;
        for (int k = 0; k < (int) Math.pow(base, a.length); ++k) {
          int t = k;
          for (int i = 0; i < a.length; ++i) {
            a[i] = t % base;
            t /= base;
          }
          if (valid(a, w)) {
            ++count;
          }
        }
        assertEquals(Z.valueOf(count), seq.next());
      }
    }
  }
}
