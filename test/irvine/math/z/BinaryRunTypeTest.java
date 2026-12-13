package irvine.math.z;

import java.util.Arrays;

import junit.framework.TestCase;

/**
 * Compare the run-multiset algorithms with enumerated small binary words.
 * @author Gregory Morse
 */
public class BinaryRunTypeTest extends TestCase {

  private int[] types(final int n, final boolean one) {
    return Arrays.stream(Integer.toBinaryString(n).split(one ? "0+" : "1+"))
      .filter(s -> !s.isEmpty()).mapToInt(String::length).sorted().toArray();
  }

  public void testLeastAndSuccessor() {
    for (int n = 1; n < 180; ++n) {
      for (final boolean one : new boolean[] {false, true}) {
        final int[] required = types(n, one);
        int k = 1;
        while (!Arrays.equals(required, types(k, one))) {
          ++k;
        }
        assertEquals(Z.valueOf(k), BinaryRunType.least(Z.valueOf(n), one));
        k = n + 1;
        while (!Arrays.equals(required, types(k, one))) {
          ++k;
        }
        assertEquals(Z.valueOf(k), BinaryRunType.successor(Z.valueOf(n), one));
      }
    }
  }

  public void testCount() {
    for (int n = 1; n < 180; ++n) {
      final int[] zero = types(n, false);
      final int[] one = types(n, true);
      final int lower = Integer.highestOneBit(n);
      int count = 0;
      for (int k = lower; k < 2 * lower; ++k) {
        if (Arrays.equals(zero, types(k, false)) && Arrays.equals(one, types(k, true))) {
          ++count;
        }
      }
      assertEquals(Z.valueOf(count), BinaryRunType.count(Z.valueOf(n)));
    }
  }
}
