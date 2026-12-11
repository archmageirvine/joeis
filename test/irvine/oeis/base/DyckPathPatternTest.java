package irvine.oeis.base;

import java.util.function.IntPredicate;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.base.DyckPathPattern.Mode;
import junit.framework.TestCase;

/**
 * Tests Dyck path pattern counts by independent enumeration of short paths.
 * @author Gregory Morse
 */
public class DyckPathPatternTest extends TestCase {

  private void scan(final String pattern, final int n, final int height, final String word, final long[] counts) {
    if (word.length() == 2 * n) {
      int hits = 0;
      for (int k = 0; k + pattern.length() <= word.length(); ++k) {
        if (word.startsWith(pattern, k)) {
          ++hits;
        }
      }
      ++counts[hits];
    } else {
      if (height + word.length() < 2 * n) {
        scan(pattern, n, height + 1, word + "1", counts);
      }
      if (height > 0) {
        scan(pattern, n, height - 1, word + "0", counts);
      }
    }
  }

  public void testStreamingCounts() {
    for (final String pattern : new String[]{"0", "1", "001", "1010", "101101", "110010"}) {
      final DyckPathPattern all = new DyckPathPattern(pattern, -1);
      final DyckPathPattern capped = new DyckPathPattern(pattern, 4);
      for (int n = 0; n <= 8; ++n) {
        final long[] expected = new long[2 * n + 1];
        scan(pattern, n, 0, "", expected);
        for (int k = 0; k < expected.length; ++k) {
          final Z count = Z.valueOf(expected[k]);
          assertEquals(count, all.count(n, k));
          assertEquals(k <= 4 ? count : Z.ZERO, capped.count(n, k));
        }
      }
    }
  }

  public void testVariableRows() {
    for (int n = 0; n <= 30; ++n) {
      final Z[] counts = DyckPathPattern.distribution(n, n);
      Z total = Z.ZERO;
      for (final Z count : counts) {
        total = total.add(count);
      }
      assertEquals(Functions.CATALAN.z(n), total);
      assertTrue(counts[counts.length - 1].signum() > 0);
    }
  }

  public void testAntidiagonals() {
    final DyckPathPatternArray array = new DyckPathPatternArray(1);
    for (int i = 0; i <= 8; ++i) {
      for (int n = 0; n <= i; ++n) {
        final long[] expected = new long[2 * n + 1];
        scan(Integer.toBinaryString(i - n), n, 0, "", expected);
        assertEquals(n == 0 ? Z.ZERO : Z.valueOf(expected[1]), array.next());
      }
    }
  }

  private void scanVariant(final String pattern, final Mode mode, final IntPredicate startHeight, final int steps, final int height, final String word,
                           final long[] counts) {
    if (word.length() == steps) {
      if (mode == Mode.PREFIX || height == 0) {
        int hits = 0;
        int h = 0;
        for (int i = 0; i < word.length(); ++i) {
          if (startHeight.test(h) && word.startsWith(pattern, i)) {
            ++hits;
          }
          h += word.charAt(i) == '2' ? 0 : (word.charAt(i) == '1' ? 1 : -1);
        }
        ++counts[hits];
      }
    } else {
      if ((mode == Mode.PREFIX || height + word.length() < steps) && (mode != Mode.SHORT_RUNS || !word.endsWith("11"))) {
        scanVariant(pattern, mode, startHeight, steps, height + 1, word + "1", counts);
      }
      if (height > 0 && (mode != Mode.SHORT_RUNS || !word.endsWith("00"))
        && !(mode == Mode.HILL_FREE && height == 1 && word.endsWith("1"))) {
        scanVariant(pattern, mode, startHeight, steps, height - 1, word + "0", counts);
      }
      if (mode == Mode.DISPERSED && height == 0) {
        scanVariant(pattern, mode, startHeight, steps, height, word + "2", counts);
      }
    }
  }

  public void testVariants() {
    for (final Mode mode : Mode.values()) {
      for (final String word : new String[] {"1", "10", "111", "00", "1001", "110100"}) {
        final IntPredicate[] levels = {h -> true, h -> h == 0, h -> h == 1, h -> h >= 2, h -> (h & 1) == 0};
        for (final IntPredicate levelsAccepted : levels) {
          final DyckPathPattern counter = new DyckPathPattern(word, -1, levelsAccepted, mode);
          for (int n = 0; n <= 7; ++n) {
            final int steps = mode == Mode.PREFIX || mode == Mode.DISPERSED ? n : 2 * n;
            final long[] expected = new long[steps + 1];
            scanVariant(word, mode, levelsAccepted, steps, 0, "", expected);
            for (int k = 0; k < expected.length; ++k) {
              assertEquals(Z.valueOf(expected[k]), counter.count(n, k));
            }
          }
        }
      }
    }
  }

  public void testFirstColumn() {
    final DyckPathPatternTriangle seq = new DyckPathPatternTriangle(2, "UD", 1, 1, 1, h -> true, Mode.HILL_FREE);
    assertEquals(2, seq.getOffset());
    for (final long expected : new long[] {1, 1, 1, 1, 4, 1}) {
      assertEquals(Z.valueOf(expected), seq.next());
    }
  }
}
