package irvine.oeis.a076;

import irvine.math.z.Z;
import irvine.oeis.LinearCodeCounts;
import irvine.oeis.Sequence1;

/**
 * A076837 Triangle T(n,k) read by rows giving number of inequivalent projective indecomposable binary linear [n,k] codes for (n,k) = (1,1) and n &gt;= 2, 1 &lt;= k &lt; n.
 * @author Gregory Morse
 */
public class A076837 extends Sequence1 {

  private final LinearCodeCounts mMatroids = new LinearCodeCounts(2, true);
  private int mN = 1;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > Math.max(1, mN - 1)) {
      ++mN;
      mK = 1;
    }
    return mMatroids.connected(mN, mK);
  }
}
