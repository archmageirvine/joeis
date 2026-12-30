package irvine.oeis.a217;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000670;

/**
 * A217392 Alternating sums of the squares of the ordered Bell numbers (number of preferential arrangements) A000670.
 * @author Gregory Morse
 */
public class A217392 extends Sequence0 {

  private final A000670 mOrders = new A000670();
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    mSum = mOrders.next().square().subtract(mSum);
    return mSum;
  }
}
