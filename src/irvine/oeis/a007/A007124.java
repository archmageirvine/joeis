package irvine.oeis.a007;

import irvine.math.q.Q;
import irvine.oeis.a002.A002854;

/**
 * A007124 Number of strength 1 Eulerian graphs with n nodes, 2 of odd degree.
 * @author Gregory Morse
 */
public class A007124 extends A002854 {

  // The two odd vertices must be fixed separately or interchanged.
  // Toggling their edge bijects each case with even graphs.
  static long pairs(final int[] j) {
    return (long) j[1] * (j[1] - 1) / 2 + (j.length > 2 ? j[2] : 0);
  }

  @Override
  protected Q m(final int[] j) {
    return super.m(j).multiply(pairs(j));
  }
}
