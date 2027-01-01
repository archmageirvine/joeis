package irvine.oeis.a046;

import java.util.Arrays;
import java.util.Collections;
import java.util.Set;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.graph.Quasiorders;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A046904 Number of isomorphism classes of posets with n points with property that there is no nonsingleton proper subset T for which x not in T implies x&lt;T or x&gt;T or x incomparable with every element of T; a(2) = 0 by convention.
 * @author Gregory Morse
 */
public class A046904 extends Sequence0 {

  private Set<Graph> mOrders;

  // A module containing u and v must also contain every point
  // distinguishing them. Close each pair under this rule.
  private boolean isPrime(final Graph g) {
    final int n = g.order();
    if (n == 2) {
      return false; // Both two-point orders are decomposable (series or parallel).
    }
    final int[] members = new int[n];
    final boolean[] seen = new boolean[n];
    for (int u = 0; u < n; ++u) {
      for (int v = u + 1; v < n; ++v) {
        members[0] = u;
        members[1] = v;
        Arrays.fill(seen, false);
        seen[u] = true;
        seen[v] = true;
        int size = 2;
        for (int i = 1; i < size && size < n; ++i) {
          final int w = members[i];
          for (int x = 0; x < n; ++x) {
            if (!seen[x] && (g.isAdjacent(u, x) != g.isAdjacent(w, x) || g.isAdjacent(x, u) != g.isAdjacent(x, w))) {
              members[size++] = x;
              seen[x] = true;
            }
          }
        }
        if (size < n) {
          return false;
        }
      }
    }
    return true;
  }

  /**
   * Weight a representative of an isomorphism class.
   * @param g poset
   * @return multiplicity
   */
  protected Z weight(final Graph g) {
    return Z.ONE;
  }

  @Override
  public Z next() {
    if (mOrders == null) {
      mOrders = Collections.singleton(GraphFactory.createDigraph(0));
      return Z.ONE;
    }
    mOrders = Quasiorders.extend(mOrders, true);
    Z sum = Z.ZERO;
    for (final Graph g : mOrders) {
      if (isPrime(g)) {
        sum = sum.add(weight(g));
      }
    }
    return sum;
  }
}
