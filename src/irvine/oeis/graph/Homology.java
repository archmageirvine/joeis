package irvine.oeis.graph;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.z.Z;

/**
 * Calculate reduced rational homology of graph independence complexes.
 * Needed for A403498, constructed with assistance from ChatGPT.
 * @author Sean A. Irvine
 */
public final class Homology {

  private Homology() {
  }

  /**
   * Test whether the independence complex has nonzero reduced
   * rational homology in at least one dimension.
   * @param adj symmetric adjacency matrix
   * @return true if some reduced Betti number is nonzero
   */
  public static boolean hasNonzeroReducedHomology(final boolean[][] adj) {
    final int n = adj.length;

    // Validate graph.
    for (int i = 0; i < n; ++i) {
      if (adj[i].length != n || adj[i][i]) {
        throw new IllegalArgumentException("Invalid adjacency matrix");
      }
      for (int j = 0; j < i; ++j) {
        if (adj[i][j] != adj[j][i]) {
          throw new IllegalArgumentException("Adjacency matrix not symmetric");
        }
      }
    }

    // The empty graph has reduced H_{-1} = Q.
    if (n == 0) {
      return true;
    }

    // levels[s] contains all independent sets of size s.
    // Level zero contains just the empty set.
    final List<List<BitSet>> levels = new ArrayList<>();
    final List<BitSet> empty = new ArrayList<>();
    empty.add(new BitSet(n));
    levels.add(empty);

    final BitSet candidates = new BitSet(n);
    candidates.set(0, n);

    enumerate(adj, candidates, new BitSet(n), levels);

    final int maxSize = levels.size() - 1;

    // f[s] = number of independent sets of size s.
    // r[s] = rank of boundary C_{s-1} -> C_{s-2}.
    final int[] f = new int[maxSize + 1];
    final int[] r = new int[maxSize + 2];

    for (int s = 0; s <= maxSize; ++s) {
      f[s] = levels.get(s).size();
    }

    // Augmented boundary: each vertex maps to the empty set.
    r[1] = 1;

    // Compute ranks of boundaries for simplices of size >= 2.
    for (int s = 2; s <= maxSize; ++s) {
      final List<BitSet> faces = levels.get(s - 1);
      final List<BitSet> simplices = levels.get(s);

      final Map<BitSet, Integer> faceIndex = new HashMap<>();
      for (int i = 0; i < faces.size(); ++i) {
        faceIndex.put(faces.get(i), i);
      }

      r[s] = boundaryRank(simplices, faceIndex);
    }

    // Reduced Betti number for dimension s-1:
    // beta = f[s] - rank(d_s) - rank(d_{s+1}).
    for (int s = 1; s <= maxSize; ++s) {
      if (f[s] - r[s] - r[s + 1] > 0) {
        return true;
      }
    }

    return false;
  }

  /**
   * Enumerate independent sets, excluding the empty set.
   */
  private static void enumerate(final boolean[][] adj,
                                final BitSet candidates,
                                final BitSet chosen,
                                final List<List<BitSet>> levels) {

    for (int v = candidates.nextSetBit(0);         v >= 0;         v = candidates.nextSetBit(v + 1)) {
      chosen.set(v);
      final int size = chosen.cardinality();
      while (levels.size() <= size) {
        levels.add(new ArrayList<>());
      }

      levels.get(size).add((BitSet) chosen.clone());
      final BitSet next = (BitSet) candidates.clone();
      next.clear(0, v + 1);

      for (int w = next.nextSetBit(0);           w >= 0;           w = next.nextSetBit(w + 1)) {
        if (adj[v][w]) {
          next.clear(w);
        }
      }

      enumerate(adj, next, chosen, levels);
      chosen.clear(v);
    }
  }

  /**
   * Calculate the rank of a simplicial boundary matrix over Q.
   * Sparse fraction-free elimination.
   */
  private static int boundaryRank(final List<BitSet> simplices,
                                  final Map<BitSet, Integer> faceIndex) {

    final TreeMap<Integer, TreeMap<Integer, Z>> pivots =
      new TreeMap<>();

    int rank = 0;

    for (final BitSet simplex : simplices) {

      final TreeMap<Integer, Z> vector = new TreeMap<>();

      int position = 0;
      for (int v = simplex.nextSetBit(0);
           v >= 0;
           v = simplex.nextSetBit(v + 1)) {

        final BitSet face = (BitSet) simplex.clone();
        face.clear(v);

        final Integer row = faceIndex.get(face);
        if (row == null) {
          throw new IllegalStateException("Missing face");
        }

        vector.put(row, (position & 1) == 0
          ? Z.ONE : Z.ONE.negate());
        ++position;
      }

      if (reduce(vector, pivots)) {
        ++rank;
      }
    }

    return rank;
  }

  /*
   * Sparse elimination over Q, represented by primitive integer rows.
   *
   * Each pivot has leading coefficient 1 after normalization.
   * All operations preserve the rational span.
   */
  private static boolean reduce(final TreeMap<Integer, Z> vector, final TreeMap<Integer, TreeMap<Integer, Z>> pivots) {
    while (!vector.isEmpty()) {
      final int p = vector.firstKey();
      final Z a = vector.get(p);
      final TreeMap<Integer, Z> basis = pivots.get(p);
      if (basis == null) {
        normalize(vector);
        pivots.put(p, new TreeMap<>(vector));
        return true;
      }
      final Z b = basis.get(p);
      final TreeMap<Integer, Z> result = new TreeMap<>();
      for (final Map.Entry<Integer, Z> e : vector.entrySet()) {
        final Z value = e.getValue().multiply(b);
        if (!value.isZero()) {
          result.put(e.getKey(), value);
        }
      }

      for (final Map.Entry<Integer, Z> e : basis.entrySet()) {
        final int key = e.getKey();
        final Z value = e.getValue().multiply(a);
        final Z old = result.get(key);
        final Z updated = (old == null ? Z.ZERO : old).subtract(value);
        if (updated.isZero()) {
          result.remove(key);
        } else {
          result.put(key, updated);
        }
      }

      vector.clear();
      vector.putAll(result);

      if (!vector.isEmpty()) {
        normalize(vector);
      }
    }

    return false;
  }

  /**
   * Divide by coefficient GCD and make the leading coefficient positive.
   */
  private static void normalize(final TreeMap<Integer, Z> vector) {
    Z gcd = Z.ZERO;

    for (final Z value : vector.values()) {
      gcd = gcd.gcd(value.abs());
      if (Z.ONE.equals(gcd)) {
        break;
      }
    }

    if (!Z.ONE.equals(gcd)) {
      for (final Map.Entry<Integer, Z> e : vector.entrySet()) {
        e.setValue(e.getValue().divide(gcd));
      }
    }

    if (vector.firstEntry().getValue().signum() < 0) {
      for (final Map.Entry<Integer, Z> e : vector.entrySet()) {
        e.setValue(e.getValue().negate());
      }
    }
  }
}
