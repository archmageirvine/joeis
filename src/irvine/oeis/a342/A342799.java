package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.a000.A000002;

/**
 * A342799 Numbers m such that there are more 1s than 2s in {K(1), .., K(m)}, where K = A000002 (Kolakoski sequence).
 * @author Gregory Morse
 */
public class A342799 extends A000002 {

  private long mBalance = 0;

  @Override
  public Z next() {
    do {
      mBalance += super.next().isOne() ? 1 : -1;
    } while (mBalance <= 0);
    return Z.valueOf(mN + 1);
  }
}
