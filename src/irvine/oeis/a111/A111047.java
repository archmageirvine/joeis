package irvine.oeis.a111;

import irvine.math.ContinuedFractionUtils;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A111047 Product of continued fraction terms of H(n) = Sum_{k=1..n} 1/k.
 * @author Gregory Morse
 */
public class A111047 extends Sequence1 {

  private Q mH = Q.ZERO;
  private long mN = 0;

  @Override
  public Z next() {
    mH = mH.add(new Q(1, ++mN));
    return ContinuedFractionUtils.continuedFractionProduct(mH);
  }
}
