package irvine.oeis.a050;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A050383 Permutation rooted trees with n nodes.
 * @author Sean A. Irvine
 */
public class A050383 extends AbstractSequence {

  private final List<Z> mA = new ArrayList<>();
  private final List<Z> mLog = new ArrayList<>(List.of(Z.ZERO));

  protected A050383(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A050383() {
    this(1);
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Z.ONE);
      return Z.ONE;
    }
    // A(x) = Product_{k>=1} 1/(1-B(x^k)), with B(x) = x*A(x).
    // First compute [x^n] x*B'(x)/(1-B(x)).
    Z t = mA.get(n - 1).multiply(n);
    for (int k = 1; k < n; ++k) {
      t = t.add(mLog.get(k).multiply(mA.get(n - k - 1)));
    }
    mLog.add(t);
    // Logarithmic differentiation of the product.
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      for (int j = 1; j <= n / k; ++j) {
        sum = sum.add(mLog.get(j).multiply(k).multiply(mA.get(n - k * j)));
      }
    }
    final Z a = sum.divide(n);
    mA.add(a);
    return a;
  }
}
