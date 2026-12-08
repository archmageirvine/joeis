package irvine.oeis;

import java.awt.Point;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.a139.A139250;
import irvine.oeis.a139.A139252;
import irvine.oeis.a147.A147614;
import irvine.oeis.a160.A160120;
import irvine.oeis.a160.A160124;
import irvine.oeis.a187.A187210;
import irvine.oeis.a187.A187212;
import irvine.oeis.a188.A188344;
import irvine.oeis.a188.A188345;
import irvine.oeis.a188.A188346;
import irvine.oeis.a210.A210838;
import irvine.oeis.a211.A211000;
import irvine.oeis.a267.A267694;
import irvine.oeis.a267.A267698;
import junit.framework.TestCase;

/**
 * Tests for exact toothpick growth.
 * @author Gregory Morse
 */
public class ToothpickGrowthTest extends TestCase {

  private static Point move(final Point p, final int dx, final int dy) {
    return new Point(p.x + dx, p.y + dy);
  }

  public void testSquareGrid() {
    final Sequence cells = new A147614();
    final Sequence faces = new A160124();
    final Sequence segments = new A139252();
    final Sequence count = new A139250();
    final Map<Point, Integer> covered = new HashMap<>();
    final Set<Point> horizontal = new HashSet<>();
    final Set<Point> vertical = new HashSet<>();
    Set<Point> front = Set.of(new Point());
    assertEquals(Z.ZERO, cells.next());
    assertEquals(Z.ZERO, faces.next());
    assertEquals(Z.ZERO, segments.next());
    assertEquals(Z.ZERO, count.next());
    for (int n = 1; n <= 80; ++n) {
      final int dx = (n & 1) == 0 ? 1 : 0;
      final int dy = 1 - dx;
      final Set<Point> ends = new HashSet<>();
      (dx == 0 ? vertical : horizontal).addAll(front);
      for (final Point p : front) {
        covered.merge(p, 1, Integer::sum);
        final Point a = move(p, dx, dy);
        final Point b = move(p, -dx, -dy);
        covered.merge(a, 1, Integer::sum);
        covered.merge(b, 1, Integer::sum);
        ends.add(a);
        ends.add(b);
      }
      final int picks = horizontal.size() + vertical.size();
      assertEquals(Z.valueOf(picks), count.next());
      assertEquals(Z.valueOf(covered.size()), cells.next());
      assertEquals(Z.valueOf(1 + 2 * picks - covered.size()), faces.next());
      final long runs = horizontal.stream().filter(p -> !horizontal.contains(move(p, -2, 0))).count()
        + vertical.stream().filter(p -> !vertical.contains(move(p, 0, -2))).count();
      assertEquals(Z.valueOf(runs), segments.next());
      ends.removeIf(p -> covered.get(p) != 1);
      front = ends;
    }
  }

  public void testYGrowth() {
    Set<Point> active = Set.of(new Point());
    final Set<Point> seen = new HashSet<>(active);
    final Sequence seq = new A160120();
    int total = 0;
    assertEquals(Z.ZERO, seq.next());
    for (int n = 1; n <= 130; ++n) {
      total += active.size();
      assertEquals(Z.valueOf(total), seq.next());
      final Map<Point, Integer> arrivals = new HashMap<>();
      for (final Point p : active) {
        arrivals.merge(move(p, 1, 0), 1, Integer::sum);
        arrivals.merge(move(p, 0, 1), 1, Integer::sum);
        arrivals.merge(move(p, -1, -1), 1, Integer::sum);
      }
      final Set<Point> next = new HashSet<>();
      arrivals.forEach((p, k) -> {
        if (seen.add(p) && k == 1) {
          next.add(p);
        }
      });
      active = next;
    }
  }

  private static void prefix(final Sequence seq, final long... values) {
    for (final long value : values) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }

  public void testArcsAndWalks() {
    prefix(new A187210(), 0, 1, 5, 12, 24, 46, 66, 88, 128, 182);
    prefix(new A187212(), 0, 1, 3, 5, 9, 13, 21, 31, 39, 43);
    prefix(new A267694(), 0, 2, 5, 9, 16, 20, 27, 39);
    prefix(new A267698(), 0, 2, 6, 13, 25, 32, 44, 59);
    prefix(new A188344(), 0, 0, 0, 1, 1, 3);
    prefix(new A188345(), 0, 0, 0, 0, 0, 3);
    prefix(new A188346(), 0, 0, 0, 0, 0, 2, 4);
    prefix(new A211000(), 0, 0, 1, 1, 2, 0, 3, -1, 4, -2);
    prefix(new A210838(), 0, 0, 1, 1, 3, 3, 0, 6, -4, 10);
  }
}
