package irvine.math.lattice;

import java.util.Arrays;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Set;

import irvine.math.lattice.GridTriangleBoxes.Congruences.Kind;
import irvine.math.z.Z;
import irvine.util.Triple;
import junit.framework.TestCase;

/**
 * Direct point-set checks of the line and triangle counters.
 * @author Gregory Morse
 */
public class GridPointLinesTest extends TestCase {

  private static int area(final int p, final int q, final int r, final int k) {
    return (q / k - p / k) * (r % k - p % k) - (r / k - p / k) * (q % k - p % k);
  }

  private static long norm(final int p, final int q, final int k) {
    final long a = p / k - q / k;
    final long b = p % k - q % k;
    return a * a + b * b;
  }

  private static long[] lengths(final int p, final int q, final int r, final int k) {
    final long[] lengths = {norm(p, q, k), norm(p, r, k), norm(q, r, k)};
    Arrays.sort(lengths);
    return lengths;
  }

  public void testLines() {
    for (int n = 1; n <= 6; ++n) {
      for (int k = 1; k <= 6; ++k) {
        final Set<BitSet> found = new HashSet<>();
        final int points = n * k;
        long collinear = 0;
        for (int p = 0; p < points; ++p) {
          for (int q = p + 1; q < points; ++q) {
            final BitSet line = new BitSet();
            for (int r = 0; r < points; ++r) {
              if (area(p, q, r, k) == 0) {
                line.set(r);
                if (r > q) {
                  ++collinear;
                }
              }
            }
            found.add(line);
          }
        }
        assertEquals(Z.valueOf(found.size()), GridPointLines.lines(n, k));
        assertEquals(Z.valueOf(collinear), GridPointLines.collinearTriples(n, k));
        for (int m = 2; m <= Math.max(n, k) + 1; ++m) {
          final int order = m;
          assertEquals(Z.valueOf(found.stream().filter(s -> s.cardinality() == order).count()), GridPointLines.lines(n, k, m));
        }
      }
    }
  }

  public void testBoxes() {
    for (int n = 1; n <= 7; ++n) {
      for (int k = 1; k <= 7; ++k) {
        int obtuse = 0;
        int acute = 0;
        int total = 0;
        final int points = n * k;
        for (int p = 0; p < k; ++p) {
          for (int q = p + 1; q < points; ++q) {
            for (int r = Math.max(q + 1, (n - 1) * k); r < points; ++r) {
              final int a = p % k;
              final int b = q % k;
              final int c = r % k;
              if (Math.min(a, Math.min(b, c)) == 0 && Math.max(a, Math.max(b, c)) == k - 1 && area(p, q, r, k) != 0) {
                final long[] s = lengths(p, q, r, k);
                final int cmp = Long.compare(s[0] + s[1], s[2]);
                ++total;
                if (cmp < 0) {
                  ++obtuse;
                } else if (cmp > 0) {
                  ++acute;
                }
              }
            }
          }
        }
        assertEquals(Z.valueOf(total), GridTriangleBoxes.triangles(n, k));
        assertEquals(Z.valueOf(obtuse), GridTriangleBoxes.obtuse(n, k));
        assertEquals(Z.valueOf(acute), GridTriangleBoxes.acute(n, k));
      }
    }
  }

  public void testCongruencesAndOrigin() {
    final GridTriangleBoxes.Congruences acute = new GridTriangleBoxes.Congruences(Kind.ACUTE);
    final GridTriangleBoxes.Congruences obtuse = new GridTriangleBoxes.Congruences(Kind.OBTUSE);
    final GridTriangleBoxes.Congruences scalene = new GridTriangleBoxes.Congruences(Kind.SCALENE);
    for (int n = 1; n <= 6; ++n) {
      final Set<Triple<Long>> a = new HashSet<>();
      final Set<Triple<Long>> b = new HashSet<>();
      final Set<Triple<Long>> c = new HashSet<>();
      final Set<Triple<Long>> d = new HashSet<>();
      final int points = n * n;
      long origin = 0;
      for (int p = 0; p < points; ++p) {
        for (int q = p + 1; q < points; ++q) {
          for (int r = q + 1; r < points; ++r) {
            if (area(p, q, r, n) != 0) {
              final long[] s = lengths(p, q, r, n);
              final int cmp = Long.compare(s[0] + s[1], s[2]);
              final Triple<Long> key = new Triple<>(s[0], s[1], s[2]);
              (cmp > 0 ? a : cmp < 0 ? b : c).add(key);
              if (s[0] != s[1] && s[1] != s[2]) {
                d.add(key);
              }
              if (cmp == 0 && p == 0) {
                ++origin;
              }
            }
          }
        }
      }
      assertEquals(Z.valueOf(a.size()), acute.count(n));
      assertEquals(Z.valueOf(b.size()), obtuse.count(n));
      assertEquals(Z.valueOf(c.size()), GridTriangleBoxes.rightCongruences(n));
      assertEquals(Z.valueOf(origin), GridTriangleBoxes.rightAtOrThroughOrigin(n - 1));
      assertEquals(Z.valueOf(d.size()), scalene.count(n));
    }
  }
}
