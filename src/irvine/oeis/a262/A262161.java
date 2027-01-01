package irvine.oeis.a262;

import irvine.math.ContinuedFractionUtils;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.Collections;

/**
 * A262161 a(n) is the largest term in the continued fraction for a(n-1) + n^2/a(n-1), where a(1)=1.
 * @author Gregory Morse
 */
public class A262161 extends Sequence1 {

  private Z mA = Z.ONE;
  private long mN = 0;

  @Override
  public Z next() {
    if (++mN > 1) {
      mA = Collections.max(ContinuedFractionUtils.continuedFraction(new Q(mA.square().add(Z.valueOf(mN).square()), mA)));
    }
    return mA;
  }
}
