package irvine.oeis.a075;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A075511 Sixth column of triangle A075497.
 * @author Sean A. Irvine
 */
public class A075511 extends Sequence0 {

  private final int mK;
  private final Z mFactor;
  private int mN;

  protected A075511(final int offset, final int kMax, final long factor) {
    mK = kMax;
    mFactor = Z.valueOf(factor);
    mN = offset - 1;
  }

  /** Construct the sequence. */
  public A075511() {
    this(0, 6, 2);
  }

  @Override
  public Z next() {
    ++mN;
    return Functions.STIRLING2.z(mN + mK, mK).multiply(mFactor.pow(mN));
  }
}
