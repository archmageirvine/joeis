package irvine.oeis.a305;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.gf.ImplicitExponentialProduct;
import java.util.ArrayList;
import java.util.List;

/**
 * A305109 O.g.f. A(x,y) satisfies: [x^n] exp( n * x*A(x,y) ) * (n + y - A(x,y)) = 0 for n &gt; 0.
 * @author Gregory Morse
 */
public class A305109 extends Sequence0 {

  private final List<Sequence> mSeries = new ArrayList<>();
  private Z[] mDifferences = new Z[0];
  private int mK = 0;

  private void advance() {
    // The coefficient of x^n has degree at most n in y, so n+1 evaluations suffice.
    final int n = mSeries.size();
    final Sequence last = new ImplicitExponentialProduct(k -> k, k -> k.add(n), k -> Z.ONE, false);
    last.skip(n);
    mSeries.add(last);
    mDifferences = new Z[n + 1];
    for (int j = 0; j <= n; ++j) {
      mDifferences[j] = mSeries.get(j).next();
    }
    for (int i = 1; i <= n; ++i) {
      for (int j = n; j >= i; --j) {
        mDifferences[j] = mDifferences[j].subtract(mDifferences[j - 1]);
      }
    }
    mK = 0;
  }

  @Override
  public Z next() {
    if (mK == mDifferences.length) {
      advance();
    }
    // Convert the Newton expansion in binomial(y,j) to ordinary powers.
    Q sum = Q.ZERO;
    for (int j = mK; j < mDifferences.length; ++j) {
      sum = sum.add(new Q(mDifferences[j].multiply(Functions.STIRLING1.z(j, mK)), Functions.FACTORIAL.z(j)));
    }
    ++mK;
    return sum.toZ();
  }
}
