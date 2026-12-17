package irvine.oeis.a222;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for occupancy counts on a line.
 * @author Gregory Morse
 */
public class A222555Test extends TestCase {

  private void enumerate(final int[] cells, final int i, final int k, final boolean stay, final Set<String> seen) {
    if (i == cells.length) {
      seen.add(Arrays.toString(cells));
      return;
    }
    for (int j = Math.max(0, i - k); j <= Math.min(cells.length - 1, i + k); ++j) {
      if (stay || j != i) {
        ++cells[j];
        enumerate(cells, i + 1, k, stay, seen);
        --cells[j];
      }
    }
  }

  public void testSmall() {
    for (int size = 2; size <= 6; ++size) {
      for (int k = 1; k < size; ++k) {
        final Set<String> seen = new HashSet<>();
        enumerate(new int[size], 0, k, false, seen);
        assertEquals(Z.valueOf(seen.size()), new A222555().matrixElement(size - k, k));
        seen.clear();
        enumerate(new int[size], 0, k, true, seen);
        assertEquals(Z.valueOf(seen.size()), new A222345().matrixElement(size - k, k));
      }
    }
  }
}
