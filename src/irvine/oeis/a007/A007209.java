package irvine.oeis.a007;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A007209 Number of partitions of n into parts of sizes {a( )} is a(n).
 * @author Sean A. Irvine
 */
public class A007209 extends EulerTransform {

  private int mIndex = 6;

  /** Construct the sequence. */
  public A007209() {
    super(0, 1);
  }

  @Override
  protected Z advance() {
    // The initial distinct part sizes are 1, 2, 4 and 5. Thereafter a(k) > k.
    if (mN <= 5) {
      return mN == 3 ? Z.ZERO : Z.ONE;
    }
    if (mIndex < mN && mBs.get(mIndex).equals(Z.valueOf(mN))) {
      ++mIndex;
      return Z.ONE;
    }
    return Z.ZERO;
  }
}
