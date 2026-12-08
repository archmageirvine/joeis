package irvine.oeis;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.oeis.a170.A170875;
import irvine.oeis.a170.A170876;
import junit.framework.TestCase;

/**
 * Test paired-axis growth against a literal simulation without symmetry reduction.
 * @author Gregory Morse
 */
public class PairedToothpickTest extends TestCase {

  public void testPaired() {
    final Sequence births = new A170875();
    final Sequence total = new A170876();
    assertEquals(0, births.next().longValueExact());
    assertEquals(0, total.next().longValueExact());
    final int[] step = {1, 128, 128 * 128};
    final Set<Integer> occupied = new HashSet<>();
    occupied.add(0);
    Map<Integer, Integer> front = Map.of(0, 4);
    long sticks = 0;
    for (int n = 1; n <= 24; ++n) {
      final Map<Integer, Integer> tips = new HashMap<>();
      long added = 0;
      for (final Map.Entry<Integer, Integer> e : front.entrySet()) {
        for (int axis = 0; axis < step.length; ++axis) {
          if ((e.getValue() & 1 << axis) == 0) {
            continue;
          }
          ++added;
          tips.merge(e.getKey() + step[axis], 1 << axis, (a, b) -> 0);
          tips.merge(e.getKey() - step[axis], 1 << axis, (a, b) -> 0);
        }
      }
      final Map<Integer, Integer> next = new HashMap<>();
      for (final Map.Entry<Integer, Integer> e : tips.entrySet()) {
        if (occupied.add(e.getKey()) && e.getValue() != 0) {
          next.put(e.getKey(), 7 ^ e.getValue());
        }
      }
      front = next;
      sticks += added;
      assertEquals(added, births.next().longValueExact());
      assertEquals(sticks, total.next().longValueExact());
    }
  }
}
