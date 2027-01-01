package irvine.oeis.a404;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A404068 allocated for Wesley Ivan Hurt.
 * @author Sean A. Irvine
 */
public class A404068 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    return Z.valueOf(++mN + 1 - Functions.SOPF.l(mN) + Functions.OMEGA.i(mN)).multiply(mN).divide2();
  }
}
