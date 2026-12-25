package irvine.oeis.a370;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A370886 Number of Git graphs (also called Git feature branch graphs) with n vertices.
 * @author Gregory Morse
 */
public class A370886 extends Sequence0 {

  private int mN = -1;
  private Z[] mPrevious = {Z.ONE};
  private Z[] mEarlier = {};

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // The column generating functions satisfy
    // G_k(x) = x * (1 + (k-2)*x) * G_(k-1)(x) / (1-x).
    final Z[] row = new Z[mN + 1];
    row[0] = Z.ZERO;
    Z total = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      final Z same = k < mPrevious.length ? mPrevious[k] : Z.ZERO;
      final Z earlier = k <= mEarlier.length ? mEarlier[k - 1].multiply(k - 2) : Z.ZERO;
      row[k] = same.add(mPrevious[k - 1]).add(earlier);
      total = total.add(row[k]);
    }
    mEarlier = mPrevious;
    mPrevious = row;
    return total;
  }
}
