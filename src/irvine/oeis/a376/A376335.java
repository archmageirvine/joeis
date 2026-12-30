package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;
import irvine.oeis.a008.A008949;

/**
 * A376335 Irregular triangle read by rows: T(n,k) = A008949(n-1,k) if 0 &lt;= k &lt;= n - 2 otherwise A008949(n-1,2*n-4-k) if n - 2 &lt;= k &lt;= 2*n - 4.
 * @author Gregory Morse
 */
public class A376335 extends Sequence2 {

  private final A008949 mTriangle = new A008949();
  private int mN = 2;
  private int mK = -1;

  @Override
  public Z next() {
    if (++mK > 2 * mN - 4) {
      ++mN;
      mK = 0;
    }
    return mTriangle.get(mN - 1, Math.min(mK, 2 * mN - 4 - mK));
  }
}
