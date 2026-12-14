package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.a059.A059441;

/**
 * A400715 Number of 9-regular labeled graphs on 2n nodes.
 * @author Sean A. Irvine
 */
public class A400715 extends A059441 {

  private int mN = -2;

  @Override
  public Z next() {
    mN += 2;
    return mN == 0 ? Z.ONE : regularRow(mN).coeff(9);
  }
}
