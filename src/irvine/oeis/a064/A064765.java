package irvine.oeis.a064;

import java.util.HashSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A064765 a(n) is the smallest number such that for, all m&lt;n, both a(n)*a(m) and a(n)+a(m) are nonsquares.
 * @author Sean A. Irvine
 */
public class A064765 extends Sequence1 {

  private final HashSet<Z> mTerms = new HashSet<>();
  private final HashSet<Z> mCores = new HashSet<>();
  private Z mN = Z.ZERO;

  private boolean hasSquareSum(final Z n) {
    final Z limit = n.multiply2();
    for (Z k = n.sqrt().add(1); k.square().compareTo(limit) < 0; k = k.add(1)) {
      if (mTerms.contains(k.square().subtract(n))) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    do {
      mN = mN.add(1);
    } while (hasSquareSum(mN) || !mCores.add(Functions.CORE.z(mN)));
    mTerms.add(mN);
    return mN;
  }
}
