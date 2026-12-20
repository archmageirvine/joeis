package irvine.oeis.a085;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A085022 Integer floor of coefficients of exp(x*A(x)).
 * @author Sean A. Irvine
 */
public class A085022 extends Sequence0 {

  private final List<Q> mExp = new ArrayList<>();
  private final List<Z> mRounded = new ArrayList<>();
  private final boolean mCeiling;
  private final boolean mScaled;
  private Z mFactorial = Z.ONE;

  protected A085022(final boolean ceiling, final boolean scaled) {
    mCeiling = ceiling;
    mScaled = scaled;
  }

  /** Construct the sequence. */
  public A085022() {
    this(false, false);
  }

  @Override
  public Z next() {
    // E = exp(x A), so E' = (x A)' E, with A obtained by rounding E.
    final int n = mExp.size();
    Q t = Q.ONE;
    if (n > 0) {
      t = Q.ZERO;
      for (int k = 1; k <= n; ++k) {
        t = t.add(mExp.get(n - k).multiply(mRounded.get(k - 1)).multiply(k));
      }
      t = t.divide(n);
      mFactorial = mFactorial.multiply(n);
    }
    mExp.add(t);
    final Z r = mCeiling ? t.ceiling() : t.floor();
    mRounded.add(r);
    return mScaled ? t.multiply(mFactorial).toZ() : r;
  }
}
