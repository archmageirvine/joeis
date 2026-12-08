package irvine.oeis;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.PrimitiveHeronianTable.Triangle;
import junit.framework.TestCase;

/**
 * Check the congruence sieve against exhaustive enumeration by sorted sides.
 * @author Gregory Morse
 */
public class HeronianPerimeterTest extends TestCase {

  private static int gcd(int a, int b) {
    while (b != 0) {
      final int u = a % b;
      a = b;
      b = u;
    }
    return a;
  }

  private static List<int[]> literal(final int perimeter, final boolean primitive) {
    final List<int[]> triangles = new ArrayList<>();
    for (int a = 1; a <= perimeter / 3; ++a) {
      for (int b = a; b <= (perimeter - a) / 2; ++b) {
        final int c = perimeter - a - b;
        if (a + b <= c || primitive != (gcd(gcd(a, b), c) == 1)) {
          continue;
        }
        final long q = (long) perimeter * (perimeter - 2 * a) * (perimeter - 2 * b) * (perimeter - 2 * c);
        final long root = (long) Math.sqrt(q);
        if (root * root == q && root % 4 == 0) {
          triangles.add(new int[] {a, b, c, (int) (root / 4)});
        }
      }
    }
    return triangles;
  }

  private static String key(final long a, final long b, final long c, final long area) {
    return a + "," + b + "," + c + "," + area;
  }

  public void testPrimitiveSieve() {
    final PrimitiveHeronianTable table = new PrimitiveHeronianTable();
    for (int s = 1; s <= 170; ++s) {
      final Set<String> expected = new HashSet<>();
      for (final int[] tri : literal(2 * s, true)) {
        assertTrue(expected.add(key(tri[0], tri[1], tri[2], tri[3])));
      }
      for (final Triangle tri : table.at(s)) {
        assertTrue("Extra or repeated triangle at semiperimeter " + s,
          expected.remove(key(tri.mA, tri.mB, tri.mC, tri.mArea)));
      }
      assertTrue("Missing triangle at semiperimeter " + s, expected.isEmpty());
    }
  }

  public void testLongestSideAndAreaOrder() {
    final int max = 105;
    final int[] counts = new int[max + 1];
    final List<Integer> area = new ArrayList<>();
    for (int p = 3; p <= 3 * max; ++p) {
      for (final int[] tri : literal(p, true)) {
        if (tri[2] <= max) {
          ++counts[tri[2]];
        }
        if (tri[3] <= max) {
          area.add(tri[3]);
        }
      }
    }
    final HeronianLongestSide sides = new HeronianLongestSide(HeronianLongestSide.Mode.COUNT);
    for (int n = 1; n <= max; ++n) {
      assertEquals(Z.valueOf(counts[n]), sides.next());
    }
    final HeronianAreaStream areas = new HeronianAreaStream();
    area.sort(null);
    for (final int a : area) {
      assertEquals(Z.valueOf(a), areas.next());
    }
  }

  public void testNonprimitiveScaling() {
    final HeronianPerimeterSequence count = new HeronianPerimeterSequence(HeronianPerimeterSequence.Selection.SCALED,
      HeronianPerimeterSequence.Measure.COUNT);
    for (int p = 3; p <= 210; ++p) {
      final int n = literal(p, false).size();
      if (n != 0) {
        assertEquals(Z.valueOf(n), count.next());
      }
    }
  }
}
