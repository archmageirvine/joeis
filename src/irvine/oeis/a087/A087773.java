package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A087773 Number of common decimal digits of n and 2^n.
 * @author Sean A. Irvine
 */
public class A087773 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    return Z.valueOf(Integer.bitCount(Functions.SYNDROME.i(++mN) & Functions.SYNDROME.i(Z.ONE.shiftLeft(mN))));
  }
}
