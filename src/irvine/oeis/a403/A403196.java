package irvine.oeis.a403;

import java.util.HashSet;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.graph.GraphUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403196 Number of nonisomorphic disconnected simple graphs G such that G is word-representable by a word of length n with no two adjacent letters equal.
 * @author Sean A. Irvine
 */
public class A403196 extends Sequence1 {

  private int mN = 0;
  private final HashSet<Graph> mCanons = new HashSet<>();

  private boolean isAdjacent(final int[] word, final int u, final int v) {
    int prev = -1;
    boolean alternate = false;
    for (final int w : word) {
      if (w == u || w == v) {
        if (prev == -1) {
          prev = w;
        } else if (prev == w) {
          return false;
        } else {
          alternate = true;
          prev = w;
        }
      }
    }
    return alternate;
  }

  protected boolean accept(final Graph g) {
    return !g.isConnected();
  }

  private void search(final int[] word, final int pos, final int maxLetter) {
    if (pos == word.length) {
      // Make the graph
      final Graph g = GraphFactory.create(maxLetter + 1);
      for (int u = 0; u <= maxLetter; ++u) {
        for (int v = u + 1; v <= maxLetter; ++v) {
          if (isAdjacent(word, u, v)) {
            g.addEdge(u, v);
          }
        }
      }
      if (accept(g)) {
        mCanons.add(GraphUtils.canon(g));
      }
      return;
    }
    for (int v = 0; v <= maxLetter + 1; ++v) {
      if (pos == 0 || word[pos - 1] != v) {
        word[pos] = v;
        search(word, pos + 1, Math.max(maxLetter, v));
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    mCanons.clear();
    search(new int[mN], 0, -1);
    return Z.valueOf(mCanons.size());
  }
}
