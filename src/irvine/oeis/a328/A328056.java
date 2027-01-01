package irvine.oeis.a328;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A328056 Numbers k such that phi(k) &gt; phi(k+1) &gt; phi(k+2) where phi is the Euler totient function (A000010).
 * @author Gregory Morse
 */
public class A328056 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 16;
  private final SegmentedMultiplicativeSieve mPhi = SegmentedMultiplicativeSieve.phi(BLOCK_SIZE);
  private final int mLength;
  private final boolean mIncreasing;
  private long mStart = 1 - BLOCK_SIZE;
  private int mIndex = BLOCK_SIZE;
  private int mRun = 0;
  private long mPrevious = 0;

  protected A328056(final int length, final boolean increasing) {
    mLength = length;
    mIncreasing = increasing;
  }

  /** Construct the sequence. */
  public A328056() {
    this(3, false);
  }

  @Override
  public Z next() {
    while (true) {
      if (mIndex == BLOCK_SIZE) {
        mStart = Math.addExact(mStart, BLOCK_SIZE);
        mPhi.sieve(mStart, 1);
        mIndex = 0;
      }
      final long phi = mPhi.value(mIndex++);
      mRun = (mIncreasing ? phi > mPrevious : phi < mPrevious) ? mRun + 1 : 1;
      mPrevious = phi;
      if (mRun >= mLength) {
        return Z.valueOf(mStart + mIndex - mLength);
      }
    }
  }
}
