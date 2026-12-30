package irvine.oeis.a263;

import irvine.math.q.Q;
import irvine.oeis.a002.A002854;

/**
 * A263626 Number of inequivalent self-complementary Seidel matrices of order n.
 * @author Gregory Morse
 */
public class A263626 extends A002854 {

  @Override
  protected Q m(final int[] j) {
    // Sozanski's restriction: all cycles are even, or there are one
    // or two fixed points and all other lengths are multiples of four.
    if (j[1] > 2) {
      return Q.ZERO;
    }
    final int step = j[1] == 0 ? 2 : 4;
    for (int k = 2; k < j.length; ++k) {
      if (k % step != 0 && j[k] != 0) {
        return Q.ZERO;
      }
    }
    return super.m(j);
  }
}
