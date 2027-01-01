package irvine.oeis.a140;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A140583 Triangle read by rows: T(n,k) = Sum_{i=k..n} A140581(n,i).
 * @author Gregory Morse
 */
public class A140583 extends Sequence1 {

  private final A140581 mSeq = new A140581();
  private Z[] mRow = new Z[0];
  private int mK;

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRow = new Z[mK + 1];
      for (int k = 0; k <= mK; ++k) {
        mRow[k] = mSeq.next();
      }
      while (--mK >= 0) {
        mRow[mK] = mRow[mK].add(mRow[mK + 1]);
      }
      mK = 0;
    }
    return mRow[mK++];
  }
}
