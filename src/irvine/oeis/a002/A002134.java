package irvine.oeis.a002;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A002134 Generalized divisor function. Number of partitions of n with exactly three part sizes.
 * @author Sean A. Irvine
 */
public class A002134 extends AbstractSequence {

  /** Construct the sequence. */
  public A002134() {
    super(6);
  }

  private final List<Z> mTau = new ArrayList<>();
  private final List<Z> mT = new ArrayList<>();
  private int mN = 5;

  {
    mTau.add(Z.ZERO);
    mT.add(Z.ZERO);
  }

  @Override
  public Z next() {
    // Third elementary symmetric function of the series x^k/(1-x^k):
    // 6 e3 = p1 (p1^2 - 3 p2) + 2 p3. Cache p1 and p1^2 - 3 p2.
    ++mN;
    Z sum = Z.ZERO;
    for (int n = mTau.size(); n <= mN; ++n) {
      final Z tau = Functions.SIGMA0.z(n);
      final Z sigma = Functions.SIGMA1.z(n);
      Z t = tau.subtract(sigma).multiply(3);
      sum = Functions.SIGMA.z(2, n).subtract(sigma.multiply(3)).add(tau.multiply2());
      for (int j = 1; j < n; ++j) {
        t = t.add(mTau.get(j).multiply(mTau.get(n - j)));
        sum = sum.add(mTau.get(j).multiply(mT.get(n - j)));
      }
      mTau.add(tau);
      mT.add(t);
    }
    return sum.divide(6);
  }
}
