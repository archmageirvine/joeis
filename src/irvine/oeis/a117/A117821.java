package irvine.oeis.a117;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A117821 a(0) = a(1) = 1; for n &gt;= 2, a(n) = a(n-1) + a(n-2) - n if that number is positive and not already in the sequence, otherwise a(n) = a(n-1) + a(n-2) + n.
 * @author Gregory Morse
 */
public class A117821 extends Sequence0 {

  private final HashSet<Z> mSeen = new HashSet<>();
  private final int mShift;
  private long mN = -1;
  private Z mA;
  private Z mB = Z.ONE;

  /**
   * Construct a sequence.
   * @param initial first term
   * @param shift amount subtracted from the index
   */
  protected A117821(final long initial, final int shift) {
    mA = Z.valueOf(initial);
    mShift = shift;
  }

  /** Construct the sequence. */
  public A117821() {
    this(1, 0);
  }

  @Override
  public Z next() {
    if (++mN >= 2) {
      final Z sum = mA.add(mB);
      final Z t = sum.subtract(mN - mShift);
      mA = mB;
      mB = t.signum() > 0 && !mSeen.contains(t) ? t : sum.add(mN - mShift);
    }
    final Z res = mN == 0 ? mA : mB;
    mSeen.add(res);
    return res;
  }
}
