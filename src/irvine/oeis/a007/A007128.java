package irvine.oeis.a007;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a002.A002854;

/**
 * A007128 Number of unlabeled strength 3 Eulerian graphs with n nodes.
 * @author Gregory Morse
 */
public class A007128 extends A002854 {

  @Override
  protected Q m(final int[] j) {
    // Each edge orbit has two choices for either parity (0 or 2, 1 or 3).
    // For e edge orbits the simple-graph count is 2^(e-rank).
    int rank = 0;
    boolean odd = false;
    for (int k = 1; k < j.length; ++k) {
      rank += j[k];
      odd |= (k & 1) != 0 && j[k] != 0;
    }
    final Q simple = super.m(j);
    return simple.multiply(simple).multiply(Z.ONE.shiftLeft(odd ? rank - 1 : rank));
  }
}
