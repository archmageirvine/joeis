package irvine.oeis.a156;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A156599 Triangle T(n, k, m) = t(n, m)/(t(k, m)*t(n-k, m)), where t(n, k) = Product_{j=1..n} p(j, k+1), p(n, x) = Sum_{j=0..n} (-1)^j*A053122(n, j)*x^j, and m = 5, read by rows.
 * @author Gregory Morse
 */
public class A156599 extends Triangle {

  private final int mFactor;
  private final List<Z> mU = new ArrayList<>();

  protected A156599(final int m) {
    mFactor = 1 - m;
    mU.add(Z.ZERO);
    mU.add(Z.ONE);
  }

  /** Construct the sequence. */
  public A156599() {
    this(5);
  }

  @Override
  protected Z compute(final int n, final int k) {
    // The tridiagonal determinants satisfy U(j+1) = (1-m) U(j) - U(j-1).
    while (mU.size() <= n) {
      final int j = mU.size() - 1;
      mU.add(mU.get(j).multiply(mFactor).subtract(mU.get(j - 1)));
    }
    return k == 0 ? Z.ONE : get(n, k - 1).multiply(mU.get(n - k + 1)).divide(mU.get(k));
  }
}
