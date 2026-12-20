package irvine.oeis.a052;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A052836 INVERT transform of A052879.
 * @author Sean A. Irvine
 */
public class A052836 extends CachedSequence {

  private final ArrayList<Z> mWeigh = new ArrayList<>();
  private final EulerTransform mEuler = new EulerTransform(0, 1) {
    @Override
    protected Z advance() {
      // (1+x^k) = (1-x^(2k))/(1-x^k).
      final Z t = A052836.this.a(mN);
      return (mN & 1) == 0 ? t.subtract(A052836.this.a(mN / 2)) : t;
    }
  };

  /** Construct the sequence. */
  public A052836() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    while (mWeigh.size() < n - 1) {
      a(mWeigh.size() + 1);
    }
    // A = x W (1 + A), where W is the weigh transform of A.
    mWeigh.add(mEuler.next());
    Z sum = mWeigh.get(n - 1);
    for (int k = 1; k < n; ++k) {
      sum = sum.add(a(k).multiply(mWeigh.get(n - 1 - k)));
    }
    return sum;
  }
}
