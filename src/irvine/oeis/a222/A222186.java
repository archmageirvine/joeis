package irvine.oeis.a222;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.Permutation;

/**
 * A222186 a(n) = number of distinct ways to choose a subset of the n*2^(n-1) edges of the n-cube so that the resulting figure is connected and fully n-dimensional.
 * @author Georg Fischer
 */
public class A222186 extends Sequence1 {

  private int mN = 0;

  // Separate the component containing the lowest vertex from the arbitrary
  // edge subset on its complement. This avoids visiting all 2^32 subsets.
  private long identity(final int vertices) {
    final long[] all = new long[1 << vertices];
    final long[] connected = new long[all.length];
    long total = 0;
    for (int set = 1; set < all.length; ++set) {
      int edges = 0;
      int directions = 0;
      for (int t = set; t != 0; t &= t - 1) {
        final int v = Integer.numberOfTrailingZeros(t);
        for (int d = 1; d < vertices; d <<= 1) {
          if ((v & d) == 0 && (set & (1 << (v | d))) != 0) {
            ++edges;
            directions |= d;
          }
        }
      }
      all[set] = 1L << edges;
      long count = all[set];
      final int rest = set & (set - 1);
      for (int t = rest; t != 0; t = (t - 1) & rest) {
        count -= connected[set ^ t] * all[t];
      }
      connected[set] = count;
      // A connected spanning figure must use each varying coordinate.
      if (directions == vertices - 1) {
        total += count;
      }
    }
    return total;
  }

  private long fixed(final int[] image) {
    // Each edge is encoded by its two endpoint bits. A fixed figure is
    // a union of whole edge orbits under the given symmetry.
    final HashSet<Integer> used = new HashSet<>();
    final ArrayList<int[]> orbits = new ArrayList<>();
    for (int v = 0; v < image.length; ++v) {
      for (int d = 1; d < image.length; d <<= 1) {
        if ((v & d) == 0) {
          final int[] orbit = new int[image.length * mN / 2];
          int len = 0;
          int a = v;
          int b = v | d;
          while (used.add((1 << a) | (1 << b))) {
            orbit[len++] = (1 << a) | (1 << b);
            a = image[a];
            b = image[b];
          }
          if (len > 0) {
            orbits.add(Arrays.copyOf(orbit, len));
          }
        }
      }
    }
    long count = 0;
    final int[] adj = new int[image.length];
    for (int mask = 1; mask < 1 << orbits.size(); ++mask) {
      Arrays.fill(adj, 0);
      int vertices = 0;
      int directions = 0;
      for (int t = mask; t != 0; t &= t - 1) {
        for (final int edge : orbits.get(Integer.numberOfTrailingZeros(t))) {
          final int a = Integer.numberOfTrailingZeros(edge);
          final int b = Integer.numberOfTrailingZeros(edge & (edge - 1));
          adj[a] |= edge;
          adj[b] |= edge;
          vertices |= edge;
          directions |= a ^ b;
        }
      }
      if (directions == image.length - 1) {
        int todo = Integer.lowestOneBit(vertices);
        while (todo != 0) {
          final int a = Integer.numberOfTrailingZeros(todo);
          vertices &= ~(1 << a);
          todo = (todo | adj[a]) & vertices;
        }
        if (vertices == 0) {
          ++count;
        }
      }
    }
    return count;
  }

  @Override
  public Z next() {
    if (++mN >= 5) {
      throw new UnsupportedOperationException();
    }
    final int vertices = 1 << mN;
    long sum = 0;
    int order = 0;
    final Permutation perm = new Permutation(mN);
    int[] p;
    while ((p = perm.next()) != null) {
      for (int flip = 0; flip < vertices; ++flip) {
        // The signed permutation must have determinant +1.
        if (Permutation.isEven(p) == ((Integer.bitCount(flip) & 1) == 0)) {
          final int[] image = new int[vertices];
          boolean id = true;
          for (int v = 0; v < vertices; ++v) {
            int w = flip;
            for (int t = v; t != 0; t &= t - 1) {
              w ^= 1 << p[Integer.numberOfTrailingZeros(t)];
            }
            image[v] = w;
            id &= v == w;
          }
          sum += id ? identity(vertices) : fixed(image);
          ++order;
        }
      }
    }
    return Z.valueOf(sum).divide(order);
  }
}
