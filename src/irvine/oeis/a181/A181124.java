package irvine.oeis.a181;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A181124 Difference of two positive 5th powers.
 * @author Gregory Morse
 */
public class A181124 extends Sequence1 {

  private final TreeSet<Z> mValues = new TreeSet<>();
  private final int mPower;
  private long mN = 1;
  private Z mLast = Z.ONE;
  private Z mNext;

  protected A181124(final int power) {
    mPower = power;
    mNext = Z.TWO.pow(power);
    mValues.add(Z.ZERO);
  }

  /** Construct the sequence. */
  public A181124() {
    this(5);
  }

  @Override
  public Z next() {
    // The least positive difference in the next row is strictly increasing.
    while (mValues.isEmpty() || mNext.subtract(mLast).compareTo(mValues.first()) <= 0) {
      for (long k = 1; k <= mN; ++k) {
        mValues.add(mNext.subtract(Z.valueOf(k).pow(mPower)));
      }
      mLast = mNext;
      mNext = Z.valueOf(++mN + 1).pow(mPower);
    }
    return mValues.pollFirst();
  }
}
