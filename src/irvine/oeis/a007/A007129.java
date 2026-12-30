package irvine.oeis.a007;

import irvine.math.q.Q;

/**
 * A007129 Number of unlabeled strength 3 Eulerian graphs with n nodes, 2 of odd degree.
 * @author Gregory Morse
 */
public class A007129 extends A007128 {

  @Override
  protected Q m(final int[] j) {
    return super.m(j).multiply(A007124.pairs(j));
  }
}
