package irvine.oeis.a114;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A114829 Each term is previous term plus floor of geometric mean of all previous terms.
 * @author Gregory Morse
 */
public class A114829 extends Sequence1 {

  private final boolean mCeiling;
  private long mN = 0;
  private Z mA = Z.ONE;
  private Z mProduct = Z.ONE;

  protected A114829(final boolean ceiling) {
    mCeiling = ceiling;
  }

  /** Construct the sequence. */
  public A114829() {
    this(false);
  }

  @Override
  public Z next() {
    if (mN > 0) {
      final Z mean = mCeiling ? mProduct.subtract(1).root(mN).add(1) : mProduct.root(mN);
      mA = mA.add(mean);
      mProduct = mProduct.multiply(mA);
    }
    ++mN;
    return mA;
  }
}
