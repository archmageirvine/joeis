package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A032834 Numbers with digits 3 and 4 only.
 * @author Sean A. Irvine
 */
public class A032834 extends CachedSequence {

  protected int mParm1;
  protected int mParm2;

  /** Construct the sequence. */
  public A032834() {
    this(3, 4);
  }

  /**
   * Generic constructor with parameters
   * @param parm1 first base
   * @param parm2 second base
   */
  public A032834(final int parm1, final int parm2) {
    super(1);
    mParm1 = parm1;
    mParm2 = parm2;
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    return (n & 1) == 0
      ? a(n / 2 - 1).multiply(10).add(mParm2)
      : a((n - 1) / 2).multiply(10).add(mParm1);
  }
}
