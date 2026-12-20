package irvine.oeis.a077;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A077229 Number of compositions of n where the largest part is less than or equal to the number of parts.
 * @author Sean A. Irvine
 */
public class A077229 extends Sequence0 {

  private final A077227 mTriangle = new A077227();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      sum = sum.add(mTriangle.t(mN, k));
    }
    return sum;
  }
}
