package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a006.A006575;
import irvine.oeis.a027.A027376;
import irvine.oeis.a133.A133267;

/**
 * A303980 a(n) is the number of cyclic permutations that admit a [1,1,-1]-gridding.
 * @author Gregory Morse
 */
public class A303980 extends Sequence0 {

  private final DirectSequence mWords = DirectSequence.create(new A027376());
  private final DirectSequence mOdd = DirectSequence.create(new A006575());
  private final DirectSequence mEven = DirectSequence.create(new A133267());
  private int mN = -1;
  private final boolean mReverse;

  /** Construct the sequence. */
  public A303980() {
    this(false);
  }

  /**
   * Choose the sign pattern of the three monotone segments.
   * @param reverse use the sign pattern [1,-1,-1] rather than [1,1,-1]
   */
  protected A303980(final boolean reverse) {
    mReverse = reverse;
  }

  @Override
  public Z next() {
    if (++mN <= 2) {
      return Z.ONE;
    }
    Z total = mWords.a(mN);
    if ((mN & 1) == 0) {
      total = total.add(mReverse && (mN & 3) == 2 ? mEven.a(mN / 2) : mOdd.a(mN / 2));
    }
    total = total.divide2();
    for (int k = 2; k < mN; ++k) {
      total = total.subtract(A303979.peak(mN, k).multiply(mReverse ? mN + 1L - k : k));
    }
    return total;
  }
}
