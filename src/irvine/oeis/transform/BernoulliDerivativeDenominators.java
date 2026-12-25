package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a144.A144845;

/**
 * Denominators of fixed or first integral positive-order derivatives of Bernoulli polynomials.
 * @author Gregory Morse
 */
public class BernoulliDerivativeDenominators extends AbstractSequence {
  private final int mOrder;
  private final A144845 mDenominators = new A144845();
  private final List<Z> mEarlier = new ArrayList<>();
  private int mN;

  /**
   * Construct the sequence of denominators at a fixed derivative order.
   * @param offset first sequence index
   * @param degree first polynomial degree
   * @param order positive derivative order, or zero to return the first integral order
   */
  public BernoulliDerivativeDenominators(final int offset, final int degree, final int order) {
    super(offset);
    mN = degree - 1;
    mOrder = order;
    if (mOrder > 0) {
      for (int j = mOrder; j < degree; ++j) {
        mDenominators.next();
      }
    }
  }

  private static Z reduce(final Z denominator, final int n, final int k) {
    Z d = denominator;
    for (int i = 0; i < k && !Z.ONE.equals(d); ++i) {
      d = d.divide(d.gcd(Z.valueOf(n - i)));
    }
    return d;
  }

  @Override
  public Z next() {
    final int n = ++mN;
    if (mOrder > 0) {
      return n < mOrder ? Z.ONE : reduce(mDenominators.next(), n, mOrder);
    }
    while (mEarlier.size() < n) {
      mEarlier.add(mDenominators.next());
    }
    for (int k = 1; k < n; ++k) {
      if (Z.ONE.equals(reduce(mEarlier.get(n - k), n, k))) {
        return Z.valueOf(k);
      }
    }
    return Z.valueOf(n);
  }
}
