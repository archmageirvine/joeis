package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Comparator;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403612 Minimum number of mutually nonattacking queens on nonprime squares needed to attack all prime-numbered squares of an n X n board labeled 1 through n^2 in the Ulam spiral.
 * @author Sean A. Irvine
 */
public class A403612 extends Sequence1 {

  private int mN = 0;

  private static boolean[] sieve(final int limit) {
    final boolean[] prime = new boolean[limit + 1];
    Arrays.fill(prime, true);
    prime[0] = false;
    if (limit >= 1) {
      prime[1] = false;
    }
    for (int p = 2; p * p <= limit; ++p) {
      if (prime[p]) {
        for (int j = p * p; j <= limit; j += p) {
          prime[j] = false;
        }
      }
    }
    return prime;
  }

  private static boolean attacks(final int x1, final int y1, final int x2, final int y2) {
    final int dx = Math.abs(x1 - x2);
    final int dy = Math.abs(y1 - y2);
    return dx == 0 || dy == 0 || dx == dy;
  }

  /**
   * Exact recursive constrained set-cover search.
   * @param uncovered prime squares not yet attacked
   * @param candidates remaining possible queen positions
   * @param hits coverage bitsets
   * @param conflicts queen positions attacked by each candidate
   * @param k remaining number of queens
   * @return true if a solution exists
   */
  private static boolean cover(final BitSet uncovered, final BitSet candidates, final BitSet[] hits, final BitSet[] conflicts, final int k) {
    if (uncovered.isEmpty()) {
      return true;
    }
    if (k == 0) {
      return false;
    }
    final int size = uncovered.cardinality();
    // Order candidates by decreasing number of newly covered squares.
    final List<Integer> order = new ArrayList<>();
    for (int v = candidates.nextSetBit(0); v >= 0; v = candidates.nextSetBit(v + 1)) {
      order.add(v);
    }

    order.sort(Comparator.<Integer>comparingInt(v -> {
      final BitSet b = (BitSet) hits[v].clone();
      b.and(uncovered);
      return -b.cardinality();
    }).thenComparingInt(v -> v));

    // Previously considered candidates are removed to avoid duplicate combinations.
    final BitSet remaining = (BitSet) candidates.clone();
    for (final int v : order) {
      remaining.clear(v);
      final BitSet newCoverage = (BitSet) hits[v].clone();
      newCoverage.and(uncovered);
      final int count = newCoverage.cardinality();
      if (k * count < size) {
        break;
      }
      final BitSet nextUncovered = (BitSet) uncovered.clone();
      nextUncovered.andNot(hits[v]);
      final BitSet nextCandidates = (BitSet) remaining.clone();
      nextCandidates.andNot(conflicts[v]);
      if (cover(nextUncovered, nextCandidates, hits, conflicts, k - 1)) {
        return true;
      }
    }
    return false;
  }

  private static int a(final int n) {
    final int limit = n * n;
    final boolean[] prime = sieve(limit);

    // Generate the Ulam spiral.
    // Grid coordinates are shifted by offset to avoid negative indices.
    final int side = 2 * n + 3;
    final int offset = n + 1;
    final boolean[][] occupied = new boolean[side][side];

    final List<int[]> p = new ArrayList<>();
    final List<int[]> q = new ArrayList<>();

    int x = 0;
    int y = 0;
    int dx = 1;
    int dy = 0;
    for (int i = 1; i <= limit; ++i) {
      if (prime[i]) {
        p.add(new int[] {x, y});
      } else {
        q.add(new int[] {x, y});
      }
      occupied[x + offset][y + offset] = true;
      x += dx;
      y += dy;
      // Turn left if the square to the left is unoccupied.
      if (!occupied[x - dy + offset][y + dx + offset]) {
        final int t = dx;
        dx = -dy;
        dy = t;
      }
    }
    final int np = p.size();
    final int nq = q.size();

    // hits[v] is the set of prime squares attacked by queen v.
    final BitSet[] hits = new BitSet[nq];
    // conflicts[v] is the set of queen positions that
    // cannot be used together with queen v.
    final BitSet[] conflicts = new BitSet[nq];

    for (int v = 0; v < nq; ++v) {
      hits[v] = new BitSet(np);
      conflicts[v] = new BitSet(nq);
      final int qx = q.get(v)[0];
      final int qy = q.get(v)[1];
      for (int j = 0; j < np; ++j) {
        final int[] pos = p.get(j);
        if (attacks(qx, qy, pos[0], pos[1])) {
          hits[v].set(j);
        }
      }
      for (int w = 0; w < nq; ++w) {
        final int[] pos = q.get(w);
        if (attacks(qx, qy, pos[0], pos[1])) {
          conflicts[v].set(w);
        }
      }
    }

    // All prime squares initially need to be attacked.
    final BitSet uncovered = new BitSet(np);
    uncovered.set(0, np);
    final BitSet candidates = new BitSet(nq);
    candidates.set(0, nq);

    // Find the minimum number of mutually nonattacking queens.
    for (int k = 0; k <= n; ++k) {
      if (cover(uncovered, candidates, hits, conflicts, k)) {
        return k;
      }
    }

    throw new RuntimeException("No solution for n=" + n);
  }

  @Override
  public Z next() {
    return Z.valueOf(a(++mN));
  }
}
