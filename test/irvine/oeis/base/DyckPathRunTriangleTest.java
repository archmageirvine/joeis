package irvine.oeis.base;

import java.util.function.IntUnaryOperator;
import java.util.function.ToIntFunction;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import irvine.math.z.Z;
import irvine.oeis.base.DyckPathRunTriangle.Mode;
import irvine.oeis.base.DyckPathRunTriangle.Statistic;
import junit.framework.TestCase;

/**
 * Tests Dyck-run statistics by literal enumeration.
 * @author Gregory Morse
 */
public class DyckPathRunTriangleTest extends TestCase {

  private static final Pattern PLATEAU = Pattern.compile("U(?:UD)+D");
  private static final Pattern PYRAMID = Pattern.compile("U+D+");
  private static final Pattern UNIT_RUN = Pattern.compile("(?<!U)U(?!U)|(?<!D)D(?!D)");

  private static void visit(final Mode mode, final int length, final int height, final String word, final long[] counts,
                            final ToIntFunction<String> score) {
    if (word.length() == length) {
      if ((mode == Mode.PREFIX || height == 0)
        && (mode != Mode.SHORT_RUNS || (!word.contains("UUU") && !word.contains("DDD")))
        && (mode != Mode.NO_UNIT_RUN || !UNIT_RUN.matcher(word).find())) {
        ++counts[score.applyAsInt(word)];
      }
    } else {
      visit(mode, length, height + 1, word + "U", counts, score);
      if (height > 0) {
        visit(mode, length, height - 1, word + "D", counts, score);
      } else if (mode == Mode.DISPERSED) {
        visit(mode, length, height, word + "H", counts, score);
      }
    }
  }

  private static void check(final Mode mode, final Statistic statistic, final IntUnaryOperator columns,
                            final ToIntFunction<String> score) {
    final DyckPathRunTriangle seq = new DyckPathRunTriangle(mode, statistic, columns);
    for (int n = 0; n <= 6; ++n) {
      final long[] expected = new long[Math.max(0, columns.applyAsInt(n)) + 1];
      visit(mode, mode == Mode.DISPERSED || mode == Mode.PREFIX ? n : 2 * n, 0, "", expected, score);
      for (final long value : expected) {
        assertEquals(Z.valueOf(value), seq.next());
      }
    }
  }

  private static int plateauScore(final String word, final boolean peaks, final int minimum) {
    final Matcher m = PLATEAU.matcher(word);
    int total = 0;
    while (m.find()) {
      final int count = (m.end() - m.start() - 2) / 2;
      if (count >= minimum) {
        total += peaks ? count : 1;
      }
    }
    return total;
  }

  public void testPlateaux() {
    check(Mode.DYCK, Statistic.PLATEAUX, n -> n / 2, w -> plateauScore(w, false, 1));
    check(Mode.DYCK, Statistic.PLATEAU_PEAKS, n -> n - 1, w -> plateauScore(w, true, 1));
    check(Mode.SHORT_RUNS, Statistic.DOUBLE_PLATEAUX, n -> n / 3, w -> plateauScore(w, false, 2));
  }

  private static int groundScore(final String word, final int length) {
    int height = 0;
    int start = 0;
    int total = 0;
    for (int i = 0; i < word.length(); ++i) {
      final char d = word.charAt(i);
      height += d == 'U' ? 1 : (d == 'D' ? -1 : 0);
      if (height == 0) {
        final String component = word.substring(start, i + 1);
        if ((length == 0 || component.length() == length) && PYRAMID.matcher(component).matches()) {
          ++total;
        }
        start = i + 1;
      }
    }
    return total;
  }

  public void testGroundPyramids() {
    check(Mode.DISPERSED, Statistic.BASE_PYRAMIDS, n -> n / 2, w -> groundScore(w, 0));
    check(Mode.PREFIX, Statistic.BASE_PYRAMIDS, n -> n / 2, w -> groundScore(w, 0));
    check(Mode.NO_UNIT_RUN, Statistic.BASE_DOUBLE_PEAKS, n -> n / 2, w -> groundScore(w, 4));
  }

  public void testPyramidWeight() {
    check(Mode.NO_UNIT_RUN, Statistic.PYRAMID_WEIGHT, n -> n, w -> {
      final Matcher m = PYRAMID.matcher(w);
      int total = 0;
      while (m.find()) {
        final String peak = m.group();
        final int up = peak.indexOf('D');
        total += Math.min(up, peak.length() - up);
      }
      return total;
    });
  }
}
