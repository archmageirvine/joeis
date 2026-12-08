package irvine.oeis;

import java.util.NavigableSet;
import java.util.TreeSet;

import irvine.oeis.a377.A377091;
import junit.framework.TestCase;

/**
 * Compare the signed prefix statistics with a literal square-distance scan.
 * @author Gregory Morse
 */
public class SquareDistanceStreamsTest extends TestCase {

  public void testPrefix() {
    final Sequence source = new A377091();
    final Sequence gaps = new SquareDistancePrefixSequence(0, SquareDistancePrefixSequence.Measure.LARGEST_GAP);
    final Sequence center = new SquareDistancePrefixSequence(0, SquareDistancePrefixSequence.Measure.CENTRAL_LENGTH);
    final Sequence neighbors = new SquareDistancePrefixSequence(0, SquareDistancePrefixSequence.Measure.SQUARE_NEIGHBORS);
    final NavigableSet<Integer> set = new TreeSet<>();
    int last = 0;
    for (int n = 0; n < 300; ++n) {
      int v = 0;
      if (n > 0) {
        int k = 1;
        while (true) {
          if (!set.contains(k) && square(Math.abs(k - last))) {
            v = k;
            break;
          }
          if (!set.contains(-k) && square(Math.abs(-k - last))) {
            v = -k;
            break;
          }
          ++k;
        }
      }
      assertEquals(v, source.next().intValueExact());
      int adjacent = 0;
      for (final int w : set) {
        if (square(Math.abs(v - w))) {
          ++adjacent;
        }
      }
      assertEquals(adjacent, neighbors.next().intValueExact());
      set.add(v);
      int gap = 0;
      int previous = set.first();
      for (final int w : set) {
        gap = Math.max(gap, w - previous - 1);
        previous = w;
      }
      assertEquals(gap, gaps.next().intValueExact());
      int low = 0;
      int high = 0;
      while (set.contains(low - 1)) {
        --low;
      }
      while (set.contains(high + 1)) {
        ++high;
      }
      assertEquals(high - low + 1, center.next().intValueExact());
      last = v;
    }
  }

  private static boolean square(final int n) {
    final int r = (int) Math.sqrt(n);
    return r * r == n;
  }

  public void testSignRuns() {
    final Sequence counts = new SquareDistanceRunSequence(SquareDistanceRunSequence.Measure.POSITIVE_LENGTH);
    final Sequence indices = new SquareDistanceRunSequence(SquareDistanceRunSequence.Measure.CROSS_INDEX);
    for (final int n : new int[] {2, 3, 3, 5, 5}) {
      assertEquals(n, counts.next().intValueExact());
    }
    for (final int n : new int[] {2, 4, 7, 9, 12, 20}) {
      assertEquals(n, indices.next().intValueExact());
    }
  }

  public void testEndpoints() {
    final Sequence starts = new SquareDistanceRunSequence(SquareDistanceRunSequence.Measure.POSITIVE_FIRST_INDEX);
    final Sequence ends = new SquareDistanceRunSequence(SquareDistanceRunSequence.Measure.NEGATIVE_LAST_INDEX);
    final Sequence values = new SquareDistanceRunSequence(SquareDistanceRunSequence.Measure.NEGATIVE_FIRST_VALUE);
    for (final int n : new int[] {1, 5, 10, 21}) {
      assertEquals(n, starts.next().intValueExact());
    }
    for (final int n : new int[] {4, 9, 20, 31}) {
      assertEquals(n, ends.next().intValueExact());
    }
    for (final int n : new int[] {2, 4, 8, 13}) {
      assertEquals(n, values.next().intValueExact());
    }
  }

  public void testLocalEvents() {
    final Sequence opposites = new SquareDistanceLocalSequence(SquareDistanceLocalSequence.Measure.OPPOSITE_INDEX);
    final Sequence isolated = new SquareDistanceLocalSequence(SquareDistanceLocalSequence.Measure.ISOLATED_INDEX);
    for (final int n : new int[] {2, 12, 31}) {
      assertEquals(n, opposites.next().intValueExact());
    }
    for (final int n : new int[] {21, 32, 43}) {
      assertEquals(n, isolated.next().intValueExact());
    }
  }
}
