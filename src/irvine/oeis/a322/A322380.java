package irvine.oeis.a322;

import java.util.Arrays;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A322380 Numerator of the sum of inverse products of parts in all strict partitions of n.
 * @author Gregory Morse
 */
public class A322380 extends Sequence0 {

  private final boolean mNumerator;
  private int mN = -1;
  private Z[] mCoeffs = {};
  private Z mDen;

  protected A322380(final boolean numerator) {
    mNumerator = numerator;
  }

  /** Construct the sequence. */
  public A322380() {
    this(true);
  }

  @Override
  public Z next() {
    if (++mN == mCoeffs.length) {
      // Clear denominators by forming the product of k + x^k.
      mCoeffs = new Z[2 * mN + 1];
      Arrays.fill(mCoeffs, Z.ZERO);
      mCoeffs[0] = Z.ONE;
      for (int k = 1; k < mCoeffs.length; ++k) {
        for (int i = mCoeffs.length - 1; i >= 0; --i) {
          mCoeffs[i] = mCoeffs[i].multiply(k).add(i >= k ? mCoeffs[i - k] : Z.ZERO);
        }
      }
      mDen = mCoeffs[0];
    }
    final Q q = new Q(mCoeffs[mN], mDen);
    return mNumerator ? q.num() : q.den();
  }
}
