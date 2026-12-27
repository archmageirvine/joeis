package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.a057.A057273;

/**
 * A401439 Number of labeled strongly connected digraphs with n arcs.
 * @author Gregory Morse
 */
public class A401439 extends A057273 {
  {
    setOffset(0);
  }

  private int mArcs = -1;

  @Override
  public Z next() {
    if (++mArcs == 0) {
      return Z.ONE;
    }
    // At least one outgoing arc per vertex, except for the singleton.
    Z sum = Z.ZERO;
    for (int k = 2; k <= mArcs; ++k) {
      sum = sum.add(strong(k, mArcs).coeff(mArcs));
    }
    return sum;
  }
}
