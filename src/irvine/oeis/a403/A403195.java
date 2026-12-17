package irvine.oeis.a403;

import irvine.math.graph.Graph;

/**
 * A403195 Number of nonisomorphic disconnected simple graphs G such that G is word-representable by a word of length n.
 * @author Sean A. Irvine
 */
public class A403195 extends A403132 {

  @Override
  protected boolean accept(final Graph g) {
    return !g.isConnected();
  }
}
