package irvine.oeis;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;

/**
 * The infinite trunk under repeated subtraction of the Zeckendorf weight.
 * @author Gregory Morse
 */
public class FibonacciBeanstalkTrunk extends Sequence0 {

  private final Deque<Z> mPending = new ArrayDeque<>();
  private final boolean mReverse;
  private Z mLower = Z.ZERO;
  private Z mUpper = Z.ONE;
  private Z mNextUpper = Z.TWO;

  /**
   * Select the order of each block between consecutive Fibonacci cut points.
   * @param reverse true to emit the block in descending order
   */
  public FibonacciBeanstalkTrunk(final boolean reverse) {
    mReverse = reverse;
    mPending.add(Z.ZERO);
  }

  @Override
  public Z next() {
    if (mPending.isEmpty()) {
      // The parent map is nondecreasing. All descents from F(k) or
      // above must therefore pass through F(k)-1, the parent of F(k).
      for (Z v = mUpper; v.compareTo(mLower) > 0; v = v.subtract(Zeckendorf.encode(v).bitCount())) {
        mPending.addLast(v);
      }
      mLower = mUpper;
      mUpper = mNextUpper;
      mNextUpper = mNextUpper.add(mLower).add(1);
    }
    return mReverse ? mPending.removeFirst() : mPending.removeLast();
  }
}
