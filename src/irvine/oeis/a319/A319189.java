package irvine.oeis.a319;

import irvine.math.graph.RegularHypergraphs;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A319189 Number of uniform regular hypergraphs spanning n vertices.
 * @author Gregory Morse
 */
public class A319189 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      sum = sum.add(new RegularHypergraphs(k, k).regular(mN).subtract(1));
    }
    return sum;
  }
}
