package irvine.oeis.a034;

import irvine.math.z.Z;
import irvine.oeis.LinearCodeCounts;
import irvine.oeis.Sequence1;

/**
 * A034254 Triangle read by rows giving T(n,k) = number of inequivalent indecomposable linear [ n,k ] binary codes without 0 columns (n &gt;= 2, 1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A034254 extends Sequence1 {

  private final LinearCodeCounts mMatroids = new LinearCodeCounts(2, false);
  private int mN = 1;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK >= mN) {
      ++mN;
      mK = 1;
    }
    return mMatroids.connected(mN, mK);
  }
}
