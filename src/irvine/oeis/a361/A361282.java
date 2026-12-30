package irvine.oeis.a361;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A361282 Number of rank n+1 simple connected series-parallel matroids on [2n].
 * @author Gregory Morse
 */
public class A361282 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ZERO;
    }
    // In the derivative of the simple connected e.g.f., divide by y
    // and set y=t/x^2. The leading term H satisfies H=exp(t*H^2/2).
    // The coefficient of 1/x is (t*H^2*(H-1)-t^2*H^4/3)/(1-t*H^2).
    // Extract t^n by Lagrange inversion and restore the factorial.
    final Z f = Functions.FACTORIAL.z(2 * mN - 1).divide(Functions.FACTORIAL.z(mN - 1));
    return f.shiftRight(mN - 1).multiply(Z.valueOf(2L * mN + 1).pow(mN - 1))
      .subtract(f.multiply(4L * mN - 1).multiply(Z.valueOf(mN).pow(mN - 2)).divide(3));
  }
}
