package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A371033 a(n) is the integer whose binary expansion starts with 1 and such that the runs of identical bits have lengths n, n-1, n-2, ..., 3, 2, 1.
 * @author Gregory Morse
 */
public class A371033 extends Sequence1 {

  private final int mBase;
  private Z mPower = Z.ONE;
  private Z mRepunit = Z.ZERO;
  private Z mA = Z.ZERO;

  /**
   * Construct the sequence in the specified base.
   * @param base digit base
   */
  protected A371033(final int base) {
    mBase = base;
  }

  /** Construct the sequence. */
  public A371033() {
    this(2);
  }

  @Override
  public Z next() {
    mPower = mPower.multiply(mBase);
    mRepunit = mRepunit.multiply(mPower).add(mPower.subtract(1).divide(mBase - 1));
    mA = mRepunit.subtract(mA);
    return mA;
  }
}
