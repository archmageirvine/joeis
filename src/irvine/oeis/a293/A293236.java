package irvine.oeis.a293;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A293236 G.f.: Product_{i&gt;0} Sum_{j&gt;=0} (-1)^j*j!*x^(j*i).
 * @author Gregory Morse
 */
public class A293236 extends Sequence0 {

  private int mN = -1;
  private Z[] mCoeffs = {};

  @Override
  public Z next() {
    if (++mN == mCoeffs.length) {
      mCoeffs = new Z[2 * mN + 1];
      Arrays.fill(mCoeffs, Z.ZERO);
      mCoeffs[0] = Z.ONE;
      for (int k = 1; k < mCoeffs.length; ++k) {
        for (int i = mCoeffs.length - 1; i >= k; --i) {
          for (int j = 1; j <= i / k; ++j) {
            mCoeffs[i] = mCoeffs[i].add(mCoeffs[i - j * k].multiply(Functions.FACTORIAL.z(j)).multiply((j & 1) == 0 ? 1 : -1));
          }
        }
      }
    }
    return mCoeffs[mN];
  }
}
