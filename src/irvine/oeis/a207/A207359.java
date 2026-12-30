package irvine.oeis.a207;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a055.A055231;

/**
 * A207359 Indices n, not squarefree, where A055231(n) = A055231(n-A055231(n)).
 * @author Gregory Morse
 */
public class A207359 extends Sequence1 {

  private final A055231 mPowerFree = new A055231();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final long t = mPowerFree.a(++mN).longValueExact();
      if (t != mN && mPowerFree.a(mN - t).equals(Z.valueOf(t))) {
        return Z.valueOf(mN);
      }
    }
  }
}
