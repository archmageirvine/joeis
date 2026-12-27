package irvine.oeis.a050;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicLongArray;

/**
 * A050972 Smaller member of friendly pairs ordered by smallest maximal element.
 * @author Gregory Morse
 */
public class A050972 extends Sequence1 {

  private final DynamicLongArray mSigma = new DynamicLongArray();
  private final boolean mLarger;
  private int mN = 0;
  private int mK = 0;
  private int mD;
  private long mS;

  protected A050972(final boolean larger) {
    mLarger = larger;
  }

  /** Construct the sequence. */
  public A050972() {
    this(false);
  }

  @Override
  public Z next() {
    while (true) {
      // Only multiples of the reduced denominator can have this abundancy.
      while (mK < mN) {
        final int k = mK;
        mK += mD;
        if (mSigma.get(k) == mS * (k / mD)) {
          return Z.valueOf(mLarger ? mN : k);
        }
      }
      final long sigma = Functions.SIGMA1.l(++mN);
      mSigma.set(mN, sigma);
      final int g = (int) Functions.GCD.l(mN, sigma);
      mD = mN / g;
      mS = sigma / g;
      mK = mD;
    }
  }
}
