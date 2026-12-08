package irvine.oeis;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

import junit.framework.TestCase;

/**
 * Tests for state complexity of periodic words.
 * @author Gregory Morse
 */
public class PeriodicWordStateComplexityTest extends TestCase {

  private int reachable(final int base, final int period) {
    final Set<Integer> states = new HashSet<>();
    final Queue<Integer> pending = new ArrayDeque<>();
    final int start = (1 % period) * period;
    states.add(start);
    pending.add(start);
    while (!pending.isEmpty()) {
      final int state = pending.remove();
      final int stride = state / period;
      final int offset = state % period;
      for (int digit = 0; digit < base; ++digit) {
        final int next = (stride * base % period) * period + (offset + stride * digit) % period;
        if (states.add(next)) {
          pending.add(next);
        }
      }
    }
    return states.size();
  }

  public void testReachableStates() {
    for (int base = 2; base <= 24; ++base) {
      for (int period = 1; period <= 70; ++period) {
        assertEquals(base + ", " + period, reachable(base, period),
          PeriodicWordStateComplexity.count(base, period).intValueExact());
      }
    }
  }
}
