package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A005350 a(1) = a(2) = a(3) = 1, a(n) = a(a(n-1)) + a(n-a(n-1)) for n &gt;= 4.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A005350 extends CachedSequence {

  private final int mInitial;
  private final int mLag;
  private int mNext;

  protected A005350(final int offset, final int initial, final int lag) {
    super(offset);
    mNext = offset;
    mInitial = initial;
    mLag = lag;
  }

  /** Construct the sequence. */
  public A005350() {
    this(1, 3, 1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n < getOffset()) {
      throw new IllegalArgumentException();
    }
    // Fill any gap iteratively, so a first request for a large index is safe.
    while (mNext < n) {
      a(mNext);
    }
    mNext = n + 1;
    if (n <= mInitial) {
      return Z.ONE;
    }
    final Z t = a(n - mLag);
    return a(t).add(a(index.subtract(t)));
  }
}
