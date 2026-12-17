package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A108507 Number of paths of length n between two arbitrary, distinct vertices in K5, the complete graph on 5 vertices.
 * @author Georg Fischer, Gregory Morse
 */
public class A108507 extends FiniteSequence {

  protected A108507(final int vertices) {
    super(1, FINITE, new Z[0]);
    final int edges = vertices * (vertices - 1) / 2;
    final long[] counts = new long[edges + 1];
    final long[] ways = new long[1 << edges];
    final byte[] end = new byte[ways.length];
    ways[0] = 1;
    // With the start fixed at 0, degree parity determines the endpoint
    // uniquely from the set of used edges.
    for (int mask = 0; mask < ways.length; ++mask) {
      if (ways[mask] != 0) {
        final int u = end[mask];
        if (u == 1) {
          counts[Integer.bitCount(mask)] += ways[mask];
        }
        for (int v = 0; v < vertices; ++v) {
          if (v != u) {
            final int h = Math.max(u, v);
            final int bit = 1 << (h * (h - 1) / 2 + Math.min(u, v));
            if ((mask & bit) == 0) {
              ways[mask | bit] += ways[mask];
              end[mask | bit] = (byte) v;
            }
          }
        }
      }
    }
    int last = edges;
    while (counts[last] == 0) {
      --last;
    }
    for (int k = 1; k <= last; ++k) {
      add(Z.valueOf(counts[k]));
    }
  }

  /** Construct the sequence. */
  public A108507() {
    this(5);
  }
}
