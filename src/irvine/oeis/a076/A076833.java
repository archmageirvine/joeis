package irvine.oeis.a076;

import irvine.math.z.Z;
import irvine.oeis.LinearCodeCounts;
import irvine.oeis.Sequence1;

/**
 * A076833 Triangle T(n,k) read by rows giving number of inequivalent projective binary linear [n,k] codes (n &gt;= 1, 1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A076833 extends Sequence1 {

  private final LinearCodeCounts mMatroids = new LinearCodeCounts(2, true);
  private int mN = 0;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 1;
    }
    return mMatroids.count(mN, mK);
  }
}
