package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the symmetry formulas with literal noncrossing polygon dissections.
 * @author Gregory Morse
 */
public class PolygonDissectionSequenceTest extends TestCase {

  private static int chord(final int vertices, final int a, final int b) {
    return Math.min(a, b) * vertices + Math.max(a, b);
  }

  private static boolean crosses(final int vertices, final int x, final int y) {
    final int a = x / vertices;
    final int b = x % vertices;
    final int c = y / vertices;
    final int d = y % vertices;
    return a < c && c < b && b < d || c < a && a < d && d < b;
  }

  private static int[] image(final int vertices, final int[] chords, final int s, final int sign) {
    final int[] transformed = new int[chords.length];
    for (int i = 0; i < chords.length; ++i) {
      transformed[i] = chord(vertices, Math.floorMod(s + sign * (chords[i] / vertices), vertices),
        Math.floorMod(s + sign * (chords[i] % vertices), vertices));
    }
    Arrays.sort(transformed);
    return transformed;
  }

  private static void tally(final int vertices, final int[] chords, final long[] counts) {
    boolean rotated = false;
    boolean achiral = false;
    boolean smallerMirror = false;
    for (int s = 0; s < vertices; ++s) {
      if (s != 0) {
        final int relation = Arrays.compare(image(vertices, chords, s, 1), chords);
        if (relation < 0) {
          return;
        }
        rotated |= relation == 0;
      }
      final int relation = Arrays.compare(image(vertices, chords, s, -1), chords);
      achiral |= relation == 0;
      smallerMirror |= relation < 0;
    }
    ++counts[0];
    if (!smallerMirror) {
      ++counts[1];
      if (!achiral) {
        ++counts[3];
        if (!rotated) {
          ++counts[4];
        }
      }
    }
    if (achiral) {
      ++counts[2];
    }
  }

  private static void enumerate(final int vertices, final List<Integer> possible, final int[] chords,
                                final int start, final int used, final long[] counts) {
    if (used == chords.length) {
      tally(vertices, chords, counts);
      return;
    }
    for (int i = start; i + chords.length - used <= possible.size(); ++i) {
      final int x = possible.get(i);
      boolean ok = true;
      for (int j = 0; j < used && ok; ++j) {
        ok = !crosses(vertices, x, chords[j]);
      }
      if (ok) {
        chords[used] = x;
        enumerate(vertices, possible, chords, i + 1, used + 1, counts);
      }
    }
  }

  public void testPolygonDissections() {
    for (int p = 3; p <= 8; ++p) {
      for (int n = 1; n <= 5; ++n) {
        final int vertices = n * (p - 2) + 2;
        final List<Integer> possible = new ArrayList<>();
        for (int a = 0; a < vertices; ++a) {
          for (int b = a + p - 1; b < vertices && b - a < vertices - 1; b += p - 2) {
            possible.add(chord(vertices, a, b));
          }
        }
        final long[] counts = new long[5];
        enumerate(vertices, possible, new int[n - 1], 0, 0, counts);
        final PolygonDissectionSequence.Mode[] modes = PolygonDissectionSequence.Mode.values();
        for (int k = 0; k < counts.length; ++k) {
          assertEquals(p + " sides, " + n + " cells, " + modes[k], Z.valueOf(counts[k]),
            PolygonDissectionSequence.count(p, n, modes[k]));
        }
      }
    }
  }
}
