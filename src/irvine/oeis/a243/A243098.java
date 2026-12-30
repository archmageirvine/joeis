package irvine.oeis.a243;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a242.A242027;

/**
 * A243098 Number T(n,k) of endofunctions on [n] with all cycles of length k; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A243098 extends Sequence0 {

  private int mN = 0;
  private int mK = -1;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
    }
    return A242027.count(mN, j -> mK == 0 || j % mK != 0 ? Z.ZERO
      : Functions.FACTORIAL.z(j).divide(Z.valueOf(mK).pow(j / mK)).divide(Functions.FACTORIAL.z(j / mK)));
  }
}
