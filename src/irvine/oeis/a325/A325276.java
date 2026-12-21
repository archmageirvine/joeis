package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.PartitionFrequencies;
import irvine.oeis.Sequence0;

/**
 * A325276 Irregular triangle read by rows where row n is the omega-sequence of n!.
 * @author Gregory Morse
 */
public class A325276 extends Sequence0 {

  private long mN = 0;
  private int[] mRow = new int[0];
  private int mPos = 0;

  @Override
  public Z next() {
    while (mPos == mRow.length) {
      mRow = PartitionFrequencies.factorial(++mN);
      mPos = 0;
    }
    return Z.valueOf(mRow[mPos++]);
  }
}
