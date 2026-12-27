package irvine.oeis.a090;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A090552 a(1)=1; for n&gt;1, a(n) is the smallest positive integer for which sigma(a(n)) is a multiple of sigma(a(n-1)).
 * @author Gregory Morse
 */
public class A090552 extends Sequence1 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    if (mN.isZero()) {
      mN = Z.ONE;
    } else {
      final Z s = Functions.SIGMA1.z(mN);
      do {
        mN = mN.add(1);
      } while (!Functions.SIGMA1.z(mN).mod(s).isZero());
    }
    return mN;
  }
}
