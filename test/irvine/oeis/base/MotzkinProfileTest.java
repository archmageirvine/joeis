package irvine.oeis.base;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.base.MotzkinLevelTotals.Statistic;
import irvine.oeis.base.PathAreaTriangle.Weight;
import junit.framework.TestCase;

/**
 * Tests for area and visits on Motzkin and Schroeder paths.
 * @author Gregory Morse
 */
public class MotzkinProfileTest extends TestCase {

  private static void words(final List<String> result, final String s, final int length, final int height, final int flat) {
    if (length == 0) {
      if (height == 0) {
        result.add(s);
      }
      return;
    }
    words(result, s + 'U', length - 1, height + 1, flat);
    if (height > 0) {
      words(result, s + 'D', length - 1, height - 1, flat);
    }
    if (length >= flat) {
      words(result, s + 'H', length - flat, height, flat);
    }
  }

  private static List<String> paths(final int length, final int flat) {
    final List<String> paths = new ArrayList<>();
    words(paths, "", length, 0, flat);
    return paths;
  }

  private static void checkArea(final int flat, final boolean peakless, final Weight weight, final IntUnaryOperator width) {
    final PathAreaTriangle triangle = new PathAreaTriangle(flat, peakless, weight, width);
    for (int n = 0; n <= 10 / flat; ++n) {
      final int[] counts = new int[width.applyAsInt(n) + 1];
      for (final String path : paths(n * flat, flat)) {
        if (peakless && path.contains("UD")) {
          continue;
        }
        int twiceArea = 0;
        int height = 0;
        for (int j = 0; j < path.length(); ++j) {
          final char c = path.charAt(j);
          final int destination = height + (c == 'U' ? 1 : (c == 'D' ? -1 : 0));
          if (c == 'H') {
            twiceArea += 2 * height * flat;
          } else if (weight != Weight.LEVEL_AREA) {
            twiceArea += height + destination;
            if (weight == Weight.AREA_MINUS_UP && c == 'U') {
              twiceArea -= 2;
            }
          }
          height = destination;
        }
        assertEquals(0, twiceArea & 1);
        ++counts[twiceArea / 2];
      }
      for (final int count : counts) {
        assertEquals(Z.valueOf(count), triangle.next());
      }
    }
  }

  public void testArea() {
    checkArea(1, false, Weight.AREA, n -> n * n / 4);
    checkArea(2, false, Weight.AREA, n -> n * n);
    checkArea(1, true, Weight.AREA, n -> n * n / 4 - (n > 0 && (n & 1) == 0 ? 1 : 0));
    checkArea(1, true, Weight.LEVEL_AREA, n -> n * n / 8);
    checkArea(1, true, Weight.AREA_MINUS_UP, n -> (n - 1) * (n - 1) / 4);
  }

  private static int[] visits(final String s) {
    final int[] v = new int[s.length() + 1];
    v[0] = 1;
    int h = 0;
    for (int j = 0; j < s.length(); ++j) {
      final char c = s.charAt(j);
      h += c == 'U' ? 1 : (c == 'D' ? -1 : 0);
      ++v[h];
    }
    return v;
  }

  public void testVisitTriangles() {
    final MotzkinLevelVisitTriangle all = new MotzkinLevelVisitTriangle(true);
    final MotzkinLevelVisitTriangle maximum = new MotzkinLevelVisitTriangle(false);
    for (int n = 0; n <= 10; ++n) {
      final int[] visits = new int[n + 2];
      final int[] top = new int[n + 2];
      for (final String s : paths(n, 1)) {
        int count = 0;
        for (final int v : visits(s)) {
          if (v > 0) {
            ++visits[v];
            count = v;
          }
        }
        ++top[count];
      }
      for (int k = 1; k <= n + 1; ++k) {
        assertEquals(Z.valueOf(visits[k]), all.next());
        assertEquals(Z.valueOf(top[k]), maximum.next());
      }
    }
  }

  private static boolean dispersed(final String s) {
    int h = 0;
    for (int j = 0; j < s.length(); ++j) {
      final char c = s.charAt(j);
      if (c == 'H' && h != 0) {
        return false;
      }
      h += c == 'U' ? 1 : (c == 'D' ? -1 : 0);
    }
    return true;
  }

  public void testLevelTotals() {
    final MotzkinLevelTotals single = new MotzkinLevelTotals(Statistic.SINGLE_VISITS);
    final MotzkinLevelTotals doubled = new MotzkinLevelTotals(Statistic.DOUBLE_VISITS);
    final MotzkinLevelTotals levels = new MotzkinLevelTotals(Statistic.LEVELS);
    final MotzkinLevelTotals heights = new MotzkinLevelTotals(Statistic.HEIGHT);
    final MotzkinLevelTotals dispersed = new MotzkinLevelTotals(Statistic.DISPERSED_HEIGHT);
    for (int n = 0; n <= 11; ++n) {
      final List<String> paths = paths(n, 1);
      int one = 0;
      int two = 0;
      int sum = 0;
      int dispersedSum = 0;
      for (final String s : paths) {
        int size = 0;
        for (final int v : visits(s)) {
          one += v == 1 ? 1 : 0;
          two += v == 2 ? 1 : 0;
          size += v == 0 ? 0 : 1;
        }
        sum += size;
        if (dispersed(s)) {
          dispersedSum += size - 1;
        }
      }
      assertEquals(Z.valueOf(one), single.next());
      assertEquals(Z.valueOf(two), doubled.next());
      assertEquals(Z.valueOf(sum), levels.next());
      assertEquals(Z.valueOf(sum - paths.size()), heights.next());
      assertEquals(Z.valueOf(dispersedSum), dispersed.next());
    }
  }

  public void testPowerCoefficients() {
    for (final boolean level : new boolean[] {false, true}) {
      final PathPowerCoefficients powers = new PathPowerCoefficients(level);
      final int[][] expected = new int[10][10];
      expected[0][0] = 1;
      for (int n = 0; n < expected.length; ++n) {
        for (int k = 0; k < expected[n].length; ++k) {
          assertEquals(Z.valueOf(expected[n][k]), powers.coefficient(k));
          if (n + 1 < expected.length && k >= 1) {
            // From q^k = z(q^(k-1) + b*q^k + q^(k+1)).
            expected[n + 1][k] = expected[n][k - 1] + (level ? expected[n][k] : 0)
              + (k + 1 < expected[n].length ? expected[n][k + 1] : 0);
          }
        }
        powers.advance();
      }
    }
  }
}
