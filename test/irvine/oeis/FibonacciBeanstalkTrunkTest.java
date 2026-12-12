package irvine.oeis;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the block generator to a single descent from a distant cut.
 * @author Gregory Morse
 */
public class FibonacciBeanstalkTrunkTest extends TestCase {

  private int parent(final int n) {
    int lo = 1;
    int hi = 2;
    while (hi <= n) {
      final int next = lo + hi;
      lo = hi;
      hi = next;
    }
    int r = n;
    int weight = 0;
    while (r != 0) {
      if (r >= lo) {
        r -= lo;
        ++weight;
      }
      final int prev = hi - lo;
      hi = lo;
      lo = prev;
    }
    return n - weight;
  }

  public void testSinglePath() {
    final FibonacciBeanstalkTrunk forward = new FibonacciBeanstalkTrunk(false);
    final FibonacciBeanstalkTrunk reverse = new FibonacciBeanstalkTrunk(true);
    final Deque<Integer> expected = new ArrayDeque<>();
    for (int n = 1596; n > 0; n = parent(n)) {
      expected.addFirst(n);
    }
    assertEquals(Z.ZERO, forward.next());
    assertEquals(Z.ZERO, reverse.next());
    int end = 1;
    int nextEnd = 2;
    final Deque<Integer> block = new ArrayDeque<>();
    for (final int n : expected) {
      assertEquals(Z.valueOf(n), forward.next());
      block.addFirst(n);
      if (n == end) {
        for (final int v : block) {
          assertEquals(Z.valueOf(v), reverse.next());
        }
        block.clear();
        final int newEnd = end + nextEnd + 1;
        end = nextEnd;
        nextEnd = newEnd;
      }
    }
    assertTrue(block.isEmpty());
  }
}
