package irvine.oeis.a403;

import irvine.math.graph.Graph;

/**
 * A403194 Number of nonisomorphic connected simple graphs G such that G is word-representable by a word of length n.
 * @author Sean A. Irvine
 */
public class A403194 extends A403132 {

  @Override
  protected boolean accept(final Graph g) {
    return g.isConnected();
  }
}
