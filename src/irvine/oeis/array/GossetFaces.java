package irvine.oeis.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;

/**
 * Face numbers of Gosset polytopes from their simply laced Coxeter diagrams.
 * @author Gregory Morse
 */
public final class GossetFaces {

  private final int[] mNeighbors;
  private final long[] mOrders;

  private GossetFaces(final int a, final int b, final int c) {
    mNeighbors = new int[1 + a + b + c];
    mOrders = new long[1 << mNeighbors.length];
    mOrders[0] = 1;
    int index = 0;
    for (final int length : new int[] {a, b, c}) {
      int prev = 0;
      for (int j = 0; j < length; ++j) {
        ++index;
        mNeighbors[prev] |= 1 << index;
        mNeighbors[index] = 1 << prev;
        prev = index;
      }
    }
  }

  private int boundary(final int mask) {
    int neighbors = 0;
    for (int bits = mask; bits != 0; bits &= bits - 1) {
      neighbors |= mNeighbors[Integer.numberOfTrailingZeros(bits)];
    }
    return neighbors & ~mask;
  }

  // Orbit of a fundamental weight in Dynkin coordinates. Its stabilizer
  // is the parabolic subgroup obtained by deleting the selected node.
  private long order(final int mask) {
    if (mOrders[mask] == 0) {
      final int node = Integer.highestOneBit(mask);
      final Set<List<Integer>> seen = new HashSet<>();
      final List<List<Integer>> orbit = new ArrayList<>();
      final List<Integer> start = new ArrayList<>();
      for (int i = 0; i < mNeighbors.length; ++i) {
        start.add((1 << i) == node ? 1 : 0);
      }
      orbit.add(start);
      seen.add(start);
      for (int k = 0; k < orbit.size(); ++k) {
        final List<Integer> v = orbit.get(k);
        for (int bits = mask; bits != 0; bits &= bits - 1) {
          final int i = Integer.numberOfTrailingZeros(bits);
          final int x = v.get(i);
          if (x != 0) {
            final List<Integer> w = new ArrayList<>(v);
            w.set(i, -x);
            for (int adj = mNeighbors[i] & mask; adj != 0; adj &= adj - 1) {
              final int j = Integer.numberOfTrailingZeros(adj);
              w.set(j, v.get(j) + x);
            }
            if (seen.add(w)) {
              orbit.add(w);
            }
          }
        }
      }
      mOrders[mask] = orbit.size() * order(mask ^ node);
    }
    return mOrders[mask];
  }

  private void faces(final int face, final int choices, final Z[] counts) {
    final int full = mOrders.length - 1;
    // A connected subdiagram growing from the ringed node specifies a
    // face orbit. Nonadjacent unused nodes fix the face pointwise.
    final int stabilizer = full & ~(face == 0 ? choices : boundary(face));
    final int index = counts.length - 1 - Integer.bitCount(face);
    counts[index] = counts[index].add(order(full) / order(stabilizer));
    if (index > 0) {
      for (int bits = choices; bits != 0; bits &= bits - 1) {
        final int node = Integer.lowestOneBit(bits);
        final int more = mNeighbors[Integer.numberOfTrailingZeros(node)] & ~face;
        faces(face | node, (bits ^ node) | more, counts);
      }
    }
  }

  /**
   * Count facets through vertices for the E6, E7 or E8 diagram.
   * @param a length of arm with the ring at its tip
   * @param b length of second arm
   * @param c length of third arm
   * @return counts in decreasing order of dimension
   */
  public static Z[] count(final int a, final int b, final int c) {
    final int[] arms = {a, b, c};
    Arrays.sort(arms);
    if (arms[0] != 1 || arms[1] != 2 || arms[2] < 2 || arms[2] > 4) {
      throw new IllegalArgumentException();
    }
    final Z[] counts = new Z[1 + a + b + c];
    Arrays.fill(counts, Z.ZERO);
    new GossetFaces(a, b, c).faces(0, 1 << a, counts);
    return counts;
  }
}
