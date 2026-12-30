package irvine.oeis.a239;

import java.util.Collections;
import java.util.Iterator;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A239454 Array: row n shows the Look-and-Say partitions of n &gt;= 1, in Mathematica order.
 * @author Gregory Morse
 */
public class A239454 extends Sequence1 {

  private int mN = 0;
  private Iterator<int[]> mRow = Collections.emptyIterator();
  private int[] mPart = new int[0];
  private int mK = 0;

  @Override
  public Z next() {
    if (mK == mPart.length) {
      if (!mRow.hasNext()) {
        mRow = A239455.images(++mN).iterator();
      }
      mPart = mRow.next();
      mK = 0;
    }
    return Z.valueOf(mPart[mK++]);
  }
}
