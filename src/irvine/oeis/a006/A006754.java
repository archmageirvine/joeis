package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.Conjectural;

/**
 * A006754 The generalized Conway-Guy sequence w^{0}.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A006754 extends CachedSequence implements Conjectural {

  private final int mShift;
  private final long[] mInitial;
  private int mNext = 0;

  protected A006754(final int shift, final long... initial) {
    super(0);
    mShift = shift;
    mInitial = initial.clone();
  }

  /** Construct the sequence. */
  public A006754() {
    this(1, 0, 3, 5, 6, 7, 14, 25, 45, 84, 162);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n < getOffset()) {
      throw new IllegalArgumentException();
    }
    while (mNext < n) {
      a(mNext);
    }
    mNext = n + 1;
    if (n < mInitial.length) {
      return Z.valueOf(mInitial[n]);
    }
    final int lag = (int) Math.round(Math.sqrt(2L * (n - mShift)));
    return a(n - 1).multiply2().subtract(a(n - 1 - lag));
  }
}
