package irvine.oeis.a238;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008289;

/**
 * A238517 Square row sums of the table A008289 (A060016).
 * @author Gregory Morse
 */
public class A238517 extends Sequence0 {

  private final A008289 mQ = new A008289();
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k * (k + 1L) <= 2L * mN; ++k) {
      sum = sum.add(mQ.next().square());
    }
    return sum;
  }
}
