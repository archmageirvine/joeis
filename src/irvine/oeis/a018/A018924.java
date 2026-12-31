package irvine.oeis.a018;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A018924 Number of isotropic subspaces of an n-dimensional symplectic space over GF(4).
 * @author Gregory Morse
 */
public class A018924 extends Sequence1 {

  private long mN = 0;
  private Z mA = Z.ONE;

  @Override
  public Z next() {
    // Hermitian spaces over GF(4), Bachoc and Nebe, Proposition 2.4 (c1).
    if ((++mN & 1) == 0) {
      return mA.multiply(3);
    }
    if (mN > 1) {
      mA = mA.multiply(Z.ONE.shiftLeft(mN).add(1));
    }
    return mA;
  }
}
