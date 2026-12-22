package irvine.oeis.a225;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.SegmentedArithmeticEquality;
import irvine.oeis.Sequence1;

/**
 * A225757 Table of consecutive numbers with the same sum of divisors.
 * @author Gregory Morse
 */
public class A225757 extends Sequence1 {

  private final SegmentedArithmeticEquality mLeft =
    new SegmentedArithmeticEquality(1, 0, 1, 1, SegmentedMultiplicativeSieve::sigma);
  private Z mRight;
  private boolean mPending;

  @Override
  public Z next() {
    if (mPending) {
      mPending = false;
      return mRight;
    }
    final Z left = mLeft.next();
    final boolean overlap = left.equals(mRight);
    mRight = left.add(1);
    mPending = !overlap;
    return overlap ? mRight : left;
  }

  /** Construct the sequence. */
  public A225757() {
    super();
  }
}
