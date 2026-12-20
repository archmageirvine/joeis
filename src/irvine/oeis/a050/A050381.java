package irvine.oeis.a050;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A050381 Number of series-reduced planted trees with n leaves of 2 colors.
 * @author Sean A. Irvine
 */
public class A050381 extends CachedSequence {

  private final ArrayList<Z> mDivisorSums = new ArrayList<>();

  /** Construct the sequence. */
  public A050381() {
    super(1);
    mDivisorSums.add(Z.ZERO);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    while (mDivisorSums.size() < n) {
      a(mDivisorSums.size());
    }
    if (n == 1) {
      mDivisorSums.add(Z.TWO);
      return Z.TWO;
    }
    // The Euler transform is 1 + 2*A(x) - 2*x. Take its logarithmic derivative.
    Z proper = Z.ZERO;
    Z sum = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      if (n % k == 0) {
        proper = proper.add(a(k).multiply(k));
      }
      final Z e = n - k == 1 ? Z.TWO : a(n - k).multiply2();
      sum = sum.add(mDivisorSums.get(k).multiply(e));
    }
    final Z t = proper.add(sum);
    mDivisorSums.add(proper.add(t));
    return t.divide(n);
  }
}
