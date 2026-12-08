package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests aperiodic autocorrelation counts against literal word enumeration.
 * @author Gregory Morse
 */
public class DistinctAutocorrelationTest extends TestCase {

  private static long literal(final int[] word, final int i, final int lower, final int upper) {
    if (i < word.length) {
      long count = 0;
      for (int d = lower; d <= upper; ++d) {
        word[i] = d;
        count += literal(word, i + 1, lower, upper);
      }
      return count;
    }
    final Set<Long> seen = new HashSet<>();
    for (int lag = 0; lag < word.length; ++lag) {
      long value = 0;
      for (int k = lag; k < word.length; ++k) {
        value += (long) word[k] * word[k - lag];
      }
      if (!seen.add(value)) {
        return 0;
      }
    }
    return 1;
  }

  public void testSmallCounts() {
    for (int n = 1; n <= 7; ++n) {
      for (int lower = 0; lower <= 2; ++lower) {
        for (int upper = lower; upper <= 4; ++upper) {
          assertEquals(Z.valueOf(literal(new int[n], 0, lower, upper)), DistinctAutocorrelation.count(n, lower, upper));
        }
      }
    }
  }

  public void testWideAlphabet() {
    assertEquals(Z.ZERO, DistinctAutocorrelation.count(3, 0, 0));
    assertEquals(Z.valueOf(literal(new int[3], 0, 1, 66)), DistinctAutocorrelation.count(3, 1, 66));
  }

  public void testTwoFreeDigits() {
    for (int length = 4; length <= 7; ++length) {
      for (int min = 0; min <= 1; ++min) {
        final long[] grid = DistinctAutocorrelationGrid.count(length, min, 4);
        for (int size = 1; size < grid.length; ++size) {
          assertEquals(literal(new int[length], 0, min, min + size - 1), grid[size]);
        }
      }
    }
  }

  public void testAlphabetBlocks() {
    final Sequence seq = new DistinctAutocorrelationAlphabet(4, 1);
    for (int size = 1; size <= 10; ++size) {
      assertEquals(DistinctAutocorrelation.count(4, 1, size), seq.next());
    }
  }
}
