package irvine.oeis.a178;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A178415 Array T(n,k) of odd Collatz preimages read by antidiagonals.
 * @author Gregory Morse
 */
public class A178415 extends Sequence1 {

  private int mN = 0;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 1;
    }
    final long n = mN - mK + 1;
    final boolean even = (n & 1) == 0;
    return Z.valueOf(3 * n - (even ? 1 : 2)).shiftLeft(2L * mK - (even ? 1 : 0)).subtract(1).divide(3);
  }
}
