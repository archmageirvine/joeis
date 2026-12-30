package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A154618 Triangle read by rows: integer values of T(n,m) = (4*m*n+2*m+2*n-3)/3.
 * @author Gregory Morse
 */
public class A154618 extends Sequence1 {

  private long mN = 0;
  private long mK = 0;

  @Override
  public Z next() {
    while (true) {
      if (++mK > mN) {
        ++mN;
        mK = 1;
      }
      final Z t = Z.valueOf(mN).multiply(mK).multiply(4).add(2 * mN + 2 * mK - 3);
      if (t.mod(3) == 0) {
        return t.divide(3);
      }
    }
  }
}
