package irvine.oeis.a222;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A222555 T(n,k)=Number of length (n+k)X1 arrays of occupancy after each element moves up to +-k places but not 0.
 * @author Gregory Morse
 */
public class A222555 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A222555() {
    super(1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int size = n + k;
    // Hall's condition: for every subset of destinations, the union of
    // their source neighborhoods must cover their total occupancy.
    // Key: remaining pieces, then one constraint per unprocessed cell j.
    // Take the minimum slack (sources minus demand) over subsets of the
    // processed cells with j appended, before assigning the occupancy at j.
    // Encode twice the slack plus one if j itself is missing from the union.
    // At equal slack prefer no hole: a later neighbor can fill a hole,
    // increasing the slack by one, but cannot affect any earlier hole.
    final List<Integer> initial = new ArrayList<>();
    initial.add(size);
    for (int j = 1; j <= size; ++j) {
      initial.add(2 * (Math.min(size, j + k) - Math.max(1, j - k)) + 1);
    }
    Map<List<Integer>, Z> counts = Map.of(initial, Z.ONE);
    for (int i = 1; i <= size; ++i) {
      final Map<List<Integer>, Z> next = new HashMap<>();
      for (final Map.Entry<List<Integer>, Z> e : counts.entrySet()) {
        final List<Integer> key = e.getKey();
        final int left = key.get(0);
        final int bound = key.get(1);
        for (int x = Math.max(0, left - (size - i + k)); x <= Math.min(left, bound / 2); ++x) {
          final int slack = bound / 2 - x;
          final List<Integer> state = new ArrayList<>(size - i + 1);
          state.add(left - x);
          for (int j = i + 1; j <= size; ++j) {
            // Either skip i or extend a subset ending in i. Disjoint
            // neighborhoods impose no new condition. Otherwise only the
            // right endpoint and the holes at i and j can change.
            int limit = key.get(j - i + 1);
            if (j - i <= 2 * k) {
              final int extra = Math.min(size, j + k) - Math.min(size, i + k);
              final int candidate = j - i <= k ? 2 * (slack + extra + (bound & 1)) : 2 * (slack + extra - 1) + 1;
              limit = Math.min(limit, candidate);
            }
            // Slack beyond the total remaining demand cannot bind.
            state.add(Math.min(limit, 2 * (left - x)));
          }
          next.merge(state, e.getValue(), Z::add);
        }
      }
      counts = next;
    }
    return counts.getOrDefault(List.of(0), Z.ZERO);
  }
}
