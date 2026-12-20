package irvine.oeis.a001;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A001312 Number of ways of making change for n cents using coins of 1, 2, 5, 10, 50, 100 cents.
 * @author Sean A. Irvine
 */
public class A001312 extends EulerTransform {

  private final int[] mCoins;
  private int mIndex = 0;

  protected A001312(final int... coins) {
    super(0, 1);
    mCoins = coins.clone();
  }

  /** Construct the sequence. */
  public A001312() {
    this(1, 2, 5, 10, 50, 100);
  }

  @Override
  protected Z advance() {
    final int start = mIndex;
    while (mIndex < mCoins.length && mCoins[mIndex] == mN) {
      ++mIndex;
    }
    return Z.valueOf(mIndex - start);
  }
}
