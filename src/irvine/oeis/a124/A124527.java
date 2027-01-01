package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A124527 Row sums of triangle A124526.
 * @author Gregory Morse
 */
public class A124527 extends Sequence0 {

  private final A124526 mTriangle = new A124526();
  private int mN = -1;

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    final int max = ++mN / 2;
    for (int k = 0; k <= max; ++k) {
      sum = sum.add(mTriangle.next());
    }
    return sum;
  }
}
