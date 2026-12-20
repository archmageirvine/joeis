package irvine.oeis.a234;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A234621 Numbers of undirected cycles in the n-halved cube graph.
 * @author Georg Fischer
 */
public class A234621 extends LambdaSequence {

  /** Construct the sequence. */
  public A234621() {
    super(1, n -> {
      if (n > 7) {
        throw new UnsupportedOperationException("Vertex set exceeds a long mask");
      }
      // Omit the parity bit of the even-weight vertices. Neighbors then
      // differ in either one or two of the remaining coordinates.
      final int size = 1 << (n - 1);
      final long[] adj = new long[size];
      for (int i = 0; i < size; ++i) {
        for (int j = 0; j < size; ++j) {
          if (i != j && Integer.bitCount(i ^ j) <= 2) {
            adj[i] |= 1L << j;
          }
        }
      }
      // Count simple paths from 0 by visited set and endpoint.
      Map<Long, Z[]> paths = new HashMap<>();
      final Z[] start = new Z[size];
      start[0] = Z.ONE;
      paths.put(1L, start);
      Z sum = Z.ZERO;
      for (int len = 1; !paths.isEmpty(); ++len) {
        final Map<Long, Z[]> next = new HashMap<>();
        Z closed = Z.ZERO;
        for (final Map.Entry<Long, Z[]> e : paths.entrySet()) {
          for (int i = 0; i < size; ++i) {
            final Z count = e.getValue()[i];
            if (count != null) {
              if (len >= 3 && (adj[i] & 1) != 0) {
                closed = closed.add(count);
              }
              for (long bits = adj[i] & ~e.getKey(); bits != 0; bits &= bits - 1) {
                final int j = Long.numberOfTrailingZeros(bits);
                final Z[] dest = next.computeIfAbsent(e.getKey() | (1L << j), k -> new Z[size]);
                dest[j] = dest[j] == null ? count : dest[j].add(count);
              }
            }
          }
        }
        // Vertex transitivity gives all roots; remove the two orientations and len roots.
        sum = sum.add(closed.multiply(size).divide(2L * len));
        paths = next;
      }
      return sum;
    });
  }
}
