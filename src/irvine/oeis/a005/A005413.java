package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A005413 Number of non-vanishing Feynman diagrams of order 2n+1 for the electron-electron-photon proper vertex function in quantum electrodynamics (QED).
 * @author Sean A. Irvine
 */
public class A005413 extends Sequence0 {

  private final A005412 mSource = new A005412();
  private int mIndex = 0;

  @Override
  public Z next() {
    ++mIndex;
    final int n = mIndex - 1;
    if (n < 2) {
      return Z.ONE;
    }
    return mSource.a(n).add(mSource.a(n - 1).multiply(2L * n)).multiply(n - 1);
  }
}
