package irvine.oeis;

import java.awt.Point;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.a151.A151885;
import irvine.oeis.a151.A151886;
import irvine.oeis.a151.A151887;
import irvine.oeis.a151.A151888;
import irvine.oeis.a160.A160160;
import irvine.oeis.a160.A160161;
import irvine.oeis.a170.A170884;
import junit.framework.TestCase;

/**
 * Literal checks for cubic growth and row-wise toggles.
 * @author Gregory Morse
 */
public class SpatialToothpickTest extends TestCase {

  public void testFoldedGrowth() {
    final Sequence sticks = new A160160();
    final Sequence births = new A160161();
    final Sequence nodes = new A170884();
    assertEquals(Z.ZERO, sticks.next());
    assertEquals(Z.ZERO, births.next());
    assertEquals(Z.ZERO, nodes.next());
    // Unique point labels in a sufficiently large grid for these small stages.
    final Set<Integer> seen = new HashSet<>();
    seen.add(0);
    Set<Integer> front = Set.of(0);
    final int[] axis = {1, 128, 128 * 128};
    long total = 0;
    for (int n = 1; n <= 43; ++n) {
      total += front.size();
      assertEquals(Z.valueOf(total), sticks.next());
      assertEquals(Z.valueOf(front.size()), births.next());
      final int d = axis[(n + 1) % 3];
      final Map<Integer, Integer> ends = new HashMap<>();
      for (final int p : front) {
        ends.merge(p + d, 1, Integer::sum);
        ends.merge(p - d, 1, Integer::sum);
      }
      final Set<Integer> next = new HashSet<>();
      ends.forEach((p, count) -> {
        if (seen.add(p) && count == 1) {
          next.add(p);
        }
      });
      assertEquals(Z.valueOf(seen.size()), nodes.next());
      front = next;
    }
  }

  public void testToggleRows() {
    final Sequence total = new A151885();
    final Sequence births = new A151886();
    final Sequence deaths = new A151887();
    final Sequence net = new A151888();
    final Set<Point> on = new HashSet<>();
    on.add(new Point());
    assertEquals(Z.ZERO, total.next());
    assertEquals(Z.ZERO, births.next());
    assertEquals(Z.ZERO, deaths.next());
    assertEquals(Z.ZERO, net.next());
    assertEquals(Z.ONE, total.next());
    assertEquals(Z.ONE, births.next());
    assertEquals(Z.ZERO, deaths.next());
    assertEquals(Z.ONE, net.next());
    for (int n = 2; n <= 130; ++n) {
      final Map<Point, Integer> hits = new HashMap<>();
      for (final Point p : on) {
        final int dx = (p.x + p.y) & 1;
        final int dy = 1 - dx;
        hits.merge(new Point(p.x + dx, p.y + dy), 1, Integer::sum);
        hits.merge(new Point(p.x - dx, p.y - dy), 1, Integer::sum);
      }
      int added = 0;
      int removed = 0;
      for (final Map.Entry<Point, Integer> e : hits.entrySet()) {
        if (e.getValue() == 1) {
          if (on.add(e.getKey())) {
            ++added;
          } else {
            on.remove(e.getKey());
            ++removed;
          }
        }
      }
      assertEquals(Z.valueOf(on.size()), total.next());
      assertEquals(Z.valueOf(added), births.next());
      assertEquals(Z.valueOf(removed), deaths.next());
      assertEquals(Z.valueOf(added - removed), net.next());
    }
  }
}
