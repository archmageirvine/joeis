package irvine.oeis.base;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntUnaryOperator;
import java.util.function.ToIntFunction;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import irvine.math.z.Z;
import irvine.oeis.base.HorizontalPathTriangle.Mode;
import irvine.oeis.base.HorizontalPathTriangle.Statistic;
import junit.framework.TestCase;

/**
 * Tests for the horizontal-step path counter.
 * @author Gregory Morse
 */
public class HorizontalPathTriangleTest extends TestCase {

  private static void words(final List<String> result, final String s, final int length, final int height,
                            final int horizontal, final boolean prefix) {
    if (length == 0) {
      if (prefix || height == 0) {
        result.add(s);
      }
      return;
    }
    words(result, s + 'U', length - 1, height + 1, horizontal, prefix);
    if (height > 0) {
      words(result, s + 'D', length - 1, height - 1, horizontal, prefix);
    }
    if (length >= horizontal) {
      words(result, s + 'H', length - horizontal, height, horizontal, prefix);
    }
  }

  private static int height(final String s, final int end) {
    int h = 0;
    for (int i = 0; i < end; ++i) {
      h += s.charAt(i) == 'U' ? 1 : (s.charAt(i) == 'D' ? -1 : 0);
    }
    return h;
  }

  private static boolean hillFree(final String s) {
    for (int i = 0; i < s.length() - 1; ++i) {
      if (s.startsWith("UD", i) && height(s, i) == 0) {
        return false;
      }
    }
    return true;
  }

  private static boolean dispersed(final String s) {
    for (int i = 0; i < s.length(); ++i) {
      if (s.charAt(i) == 'H' && height(s, i) != 0) {
        return false;
      }
    }
    return true;
  }

  private static int occurrences(final String s, final String pattern) {
    final Matcher m = Pattern.compile(pattern).matcher(s);
    int k = 0;
    while (m.find()) {
      ++k;
    }
    return k;
  }

  private static void check(final Mode mode, final Statistic statistic, final int firstRow, final int left,
                            final IntUnaryOperator right, final ToIntFunction<String> count) {
    final int scale = mode == Mode.SCHROEDER || mode == Mode.HILL_FREE_SCHROEDER ? 2 : 1;
    final HorizontalPathTriangle triangle = new HorizontalPathTriangle(2, mode, statistic, firstRow, left, right);
    assertEquals(2, triangle.getOffset());
    for (int n = firstRow; n <= 10 / scale; ++n) {
      final List<String> paths = new ArrayList<>();
      words(paths, "", n * scale, 0, scale, mode == Mode.PREFIX);
      final int[] expected = new int[n * scale + 1];
      int max = 0;
      for (final String path : paths) {
        if ((mode != Mode.PEAKLESS || !path.contains("UD"))
          && (mode != Mode.HILL_FREE_SCHROEDER || hillFree(path))
          && (mode != Mode.DISPERSED || dispersed(path))
          && (mode != Mode.INITIAL_UP || path.startsWith("U"))) {
          final int k = count.applyAsInt(path);
          ++expected[k];
          max = Math.max(max, k);
        }
      }
      final int last = right == null ? max : right.applyAsInt(n);
      for (int k = left; k <= last; ++k) {
        assertEquals(mode + " " + statistic + " n=" + n + " k=" + k, Z.valueOf(expected[k]), triangle.next());
      }
    }
  }

  public void testHumpsAndPeaklessGaps() {
    check(Mode.MOTZKIN, Statistic.HUMP, 0, 0, n -> n / 2, s -> occurrences(s, "UH*D"));
    check(Mode.PEAKLESS, Statistic.HUMP_GAP_SIZE, 0, 0, null, s -> {
      final Matcher m = Pattern.compile("UH+D").matcher(s);
      int k = 0;
      while (m.find()) {
        k += m.end() - m.start() - 2;
      }
      return k;
    });
    check(Mode.PEAKLESS, Statistic.UHD, 0, 0, n -> n / 3, s -> occurrences(s, "UHD"));
  }

  public void testWideHorizontalSteps() {
    check(Mode.SCHROEDER, Statistic.PLATFORM, 0, 0, n -> n / 2, s -> occurrences(s, "UH+D"));
    check(Mode.SCHROEDER, Statistic.WEAK_ASCENT, 1, 1, n -> n, s -> occurrences(s, "[UH]+"));
    check(Mode.HILL_FREE_SCHROEDER, Statistic.WEAK_ASCENT, 1, 1, n -> Math.max(1, n - 1),
      s -> occurrences(s, "[UH]+"));
  }

  public void testPrefixesAndInitialUpStep() {
    check(Mode.PREFIX, Statistic.PEAK, 0, 0, n -> n / 2, s -> occurrences(s, "UD"));
    check(Mode.INITIAL_UP, Statistic.GROUND_CONTACT, 2, 1, n -> n - 1, s -> {
      int k = 0;
      for (int j = 1; j <= s.length(); ++j) {
        if (height(s, j) == 0) {
          ++k;
        }
      }
      return k;
    });
  }

  public void testDispersedAndFirstReturn() {
    check(Mode.DISPERSED, Statistic.HU, 0, 0, n -> n / 3, s -> occurrences(s, "HU"));
    check(Mode.MOTZKIN, Statistic.FIRST_RETURN, 0, 0, n -> n, s -> {
      for (int j = 1; j <= s.length(); ++j) {
        if (s.charAt(j - 1) == 'D' && height(s, j) == 0) {
          return j;
        }
      }
      return 0;
    });
  }
}
