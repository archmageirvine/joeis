package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.a052.A052265;

/**
 * A371830 Irregular triangle read by rows: T(n,k) is the number of unlabeled n-vertex hypergraphs (or set systems) with k hyperedges (none of which is empty), 0 &lt;= k &lt;= 2^n-1.
 * @author Gregory Morse
 */
public class A371830 extends A052265 {

  private int mN = 0;
  private long mK = 0;
  private Z mPrev = Z.ZERO;

  @Override
  public Z next() {
    // Removing the option of the empty edge divides each row by 1+x.
    if (mK == 1L << mN) {
      super.next();
      ++mN;
      mK = 0;
      mPrev = Z.ZERO;
    }
    ++mK;
    mPrev = super.next().subtract(mPrev);
    return mPrev;
  }
}
