package irvine.oeis.a178;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A178943 Primes that are not balanced primes (see A006562).
 * @author Gregory Morse
 */
public class A178943 extends ConsecutiveSequence {

  private boolean mFirst = true;

  /** Construct the sequence. */
  public A178943() {
    super(1, 2, 8);
  }

  @Override
  protected boolean condition() {
    return mDiffs[(mCix + 1) & mMask] != mDiffs[(mCix + 2) & mMask];
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.TWO;
    }
    return super.next();
  }
}
