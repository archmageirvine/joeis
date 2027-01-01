package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A341488 a(0) = 1, and for any n &gt; 0, a(n) = A341458(a(n-1), n).
 * @author Gregory Morse
 */
public class A341488 extends Sequence0 {

  private Z mA = Z.ONE;
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN > 0) {
      mA = A341458.product(mA, Z.valueOf(mN));
    }
    return mA;
  }
}
