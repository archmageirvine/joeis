package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.PartitionFrequencies;
import irvine.oeis.Sequence1;

/**
 * A323023 Irregular triangle read by rows where row n is the omega-sequence of n.
 * @author Gregory Morse
 */
public class A323023 extends Sequence1 {

  private long mN = 0;
  private int[] mRow = new int[0];
  private int mPos = 0;

  @Override
  public Z next() {
    while (mPos == mRow.length) {
      mRow = PartitionFrequencies.omega(++mN);
      mPos = 0;
    }
    return Z.valueOf(mRow[mPos++]);
  }
}
