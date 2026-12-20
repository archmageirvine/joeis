package irvine.oeis.a036;

import irvine.oeis.gf.EgfSequence;

/**
 * A036776 a(n) is the number of labeled rooted trees on a set of size n where each node has at most 4 neighbors that are further away from the root than the node itself.
 * @author Sean A. Irvine
 */
public class A036776 extends EgfSequence {

  /** Construct the sequence. */
  public A036776() {
    super(0, "reversion(x/(1+x+x^2/2+x^3/6+x^4/24))");
  }
}
