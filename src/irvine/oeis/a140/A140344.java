package irvine.oeis.a140;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a009.A009766;

/**
 * A140344 Catalan triangle A009766 prepended by n zeros in its n-th row.
 * @author Gregory Morse
 */
public class A140344 extends Sequence0 {

  private final A009766 mA = new A009766();
  private int mN = -1;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > 2 * mN) {
      ++mN;
      mK = 0;
    }
    return mK < mN ? Z.ZERO : mA.next();
  }
}
