package irvine.oeis.a324;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a064.A064852;

/**
 * A324513 Number of aperiodic cycle necklaces with n vertices.
 * @author Gregory Morse
 */
public class A324513 extends A064852 {

  /** Construct the sequence. */
  public A324513() {
    super();
  }

  @Override
  public Z next() {
    final Z oriented = super.next();
    if (mN < 3) {
      return mN == 1 ? Z.ONE : Z.ZERO;
    }
    return ((mN & 1) == 1 ? oriented
      : oriented.subtract(Functions.FACTORIAL.z(mN / 2 - 1).shiftLeft(mN / 2 - 2))).divide2();
  }
}
