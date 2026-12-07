package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.a032.A032531;

/**
 * A402771 Rightmost entry in the n-th row of A032531, read as a triangle.
 * @author Sean A. Irvine
 */
public class A402771 extends A032531 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    for (long k = 1; k < mN; ++k) {
      super.next();
    }
    return super.next();
  }
}
