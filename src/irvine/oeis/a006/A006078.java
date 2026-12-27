package irvine.oeis.a006;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A006078 Number of triangulated (n+2)-gons rooted at an exterior edge.
 * @author Sean A. Irvine
 */
public class A006078 extends Sequence2 {

  private int mN = 3;

  @Override
  public Z next() {
    // [x^k] sqrt(1-4x) = -2*Catalan(k-1) for k > 0.
    ++mN;
    final Z c = Functions.CATALAN.z(mN - 1).subtract(Functions.CATALAN.z(mN - 2).multiply2());
    return ((mN & 1) == 0 ? c.add(Functions.CATALAN.z(mN / 2 - 1).multiply(3)) : c).divide(4);
  }
}
