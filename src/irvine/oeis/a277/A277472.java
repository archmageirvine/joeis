package irvine.oeis.a277;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A277472 a(n) = (-i)^n * Integral_{x&gt;=0} H_n(i*x) * exp(-x), where H_n(x) is n-th Hermite polynomial, i=sqrt(-1).
 * @author Gregory Morse
 */
public class A277472 extends Sequence0 {
  private Z mValue = Z.ONE;
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN > 0) {
      mValue = mValue.multiply(2L * mN);
      if ((mN & 1) == 0) {
        mValue = mValue.add(Functions.FACTORIAL.z(mN).divide(Functions.FACTORIAL.z(mN / 2)));
      }
    }
    return mValue;
  }
}
