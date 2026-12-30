package irvine.oeis.a050;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A050176 T(n,k) = M0(n+1,k,f(n,k)), where M0(p,q,r) is the number of upright paths from (0,0) to (1,0) to (p,p-q) that meet the line y = x-r and do not rise above it and f(n,k) is the least t such that M0(n+1,k,f) is not 0.
 * @author Gregory Morse
 */
public class A050176 extends AbstractSequence {

  private final int mShift;
  private int mN = -1;
  private int mK = 0;

  protected A050176(final int offset) {
    super(offset);
    mShift = offset - 1;
  }

  /** Construct the sequence. */
  public A050176() {
    this(1);
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
    }
    // Reflect at the first crossing of the prescribed maximum.
    final int k = Math.min(mK, mN - mK);
    return Binomial.binomial(mN + mShift, k).subtract(Binomial.binomial(mN + mShift, k - 1));
  }
}
