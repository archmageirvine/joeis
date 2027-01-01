package irvine.oeis.a113;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a006.A006218;

/**
 * A113215 Repeat A006218(n) 2n+1 times.
 * @author Gregory Morse
 */
public class A113215 extends Sequence0 {

  private final A006218 mSums = new A006218();
  private long mN = -1;

  @Override
  public Z next() {
    return mSums.a(Functions.SQRT.l(++mN));
  }
}
