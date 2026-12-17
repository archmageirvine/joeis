package irvine.oeis;

import java.util.List;

import irvine.math.z.Z;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class SubtriangleOrbitCounterTest extends TestCase {

  public void testRepeatedOrbits() {
    final List<int[]> windows = List.of(new int[] {0, 0, 1, 2}, new int[] {1, 2, 2, 3});
    for (int limit = 1; limit <= 3; ++limit) {
      int count = 0;
      for (int mask = 0; mask < 16; ++mask) {
        if (Integer.bitCount(mask & 7) + (mask & 1) <= limit && Integer.bitCount(mask & 14) + ((mask >> 2) & 1) <= limit) {
          ++count;
        }
      }
      assertEquals(Z.valueOf(count), SubtriangleOrbitCounter.count(windows, new int[] {3, 0, 2, 1}, limit));
    }
  }
}
