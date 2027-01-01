package irvine.oeis.a209;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A209396 Each entry is the first of three consecutive primes with equal digital sum.
 * @author Gregory Morse
 */
public class A209396 extends Sequence1 {

  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();
  private final long[] mWindow;
  private final boolean mProduct;
  private int mHead = 0;
  private int mRun = 0;
  private long mPrevious = -1;

  protected A209396(final int width, final boolean product) {
    mWindow = new long[width];
    mProduct = product;
  }

  /** Construct the sequence. */
  public A209396() {
    this(3, false);
  }

  @Override
  public Z next() {
    while (true) {
      final long p = mPrimes.nextPrime();
      mWindow[mHead] = p;
      mHead = (mHead + 1) % mWindow.length;
      final long value = mProduct ? Functions.DIGIT_PRODUCT.l(p) : Functions.DIGIT_SUM.l(p);
      mRun = value == mPrevious ? mRun + 1 : 1;
      mPrevious = value;
      if (value != 0 && mRun >= mWindow.length) {
        return Z.valueOf(mWindow[mHead]);
      }
    }
  }
}
