package irvine.oeis.a361;

import irvine.math.function.Functions;
import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.graph.GraphUtils;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A361370 Number of weakly 3-connected simple digraphs with n unlabeled nodes.
 * @author Georg Fischer
 */
public class A361370 extends AbstractSequence {

  private int mN = 3;

  /** Construct the sequence. */
  public A361370() {
    super(4);
  }

  private Z count(final Graph g, final int[] p, final boolean[][] seen, final int pos) {
    for (int i = pos; i < mN * mN; ++i) {
      final int a = i / mN;
      final int b = i % mN;
      if (a < b && !seen[a][b]) {
        int u = a;
        int v = b;
        do {
          seen[u][v] = true;
          seen[v][u] = true;
          u = p[u];
          v = p[v];
        } while (!seen[u][v]);
        // Either omit the entire orbit or include it. If the permutation
        // reverses an edge, only the bidirected choice is invariant.
        final int ways = u == a ? 3 : 1;
        final Z absent = count(g, p, seen, i + 1);
        u = a;
        v = b;
        do {
          g.addEdge(u, v);
          u = p[u];
          v = p[v];
        } while (!g.isAdjacent(u, v));
        final Z present = count(g, p, seen, i + 1);
        u = a;
        v = b;
        do {
          g.removeEdge(u, v);
          seen[u][v] = false;
          seen[v][u] = false;
          u = p[u];
          v = p[v];
        } while (seen[u][v]);
        return absent.add(present.multiply(ways));
      }
    }
    return GraphUtils.isKConnected(g, 3) ? Z.ONE : Z.ZERO;
  }

  @Override
  public Z next() {
    final IntegerPartition parts = new IntegerPartition(++mN);
    final Graph g = GraphFactory.create(mN);
    final boolean[][] seen = new boolean[mN][mN];
    final int[] p = new int[mN];
    Z sum = Z.ZERO;
    int[] part;
    while ((part = parts.next()) != null) {
      int k = 0;
      for (final int len : part) {
        for (int i = 0; i < len; ++i) {
          p[k + i] = k + (i + 1) % len;
        }
        k += len;
      }
      sum = sum.add(IntegerPartition.permCount(part).multiply(count(g, p, seen, 1)));
    }
    return sum.divide(Functions.FACTORIAL.z(mN));
  }
}
