package irvine.oeis.a093;

import irvine.math.z.Z;
import irvine.oeis.a159.A159257;

/**
 * A093614 Numbers n such that F_n(x) and F_n(1-x) have a common factor mod 2, with F_n(x) = U(n-1,x/2) the monic Chebyshev polynomials of second kind.
 * @author Sean A. Irvine
 */
public class A093614 extends A159257 {

  private long mN = 1;

  @Override
  public Z next() {
    do {
      ++mN;
    } while (super.next().isZero());
    return Z.valueOf(mN);
  }
}
