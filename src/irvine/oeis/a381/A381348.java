package irvine.oeis.a381;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A381348 Irregular triangle read by rows in which row n lists the largest subset of Z/nZ fixed by x -&gt; x^2.
 * @author Gregory Morse
 */
public class A381348 extends Sequence1 {

  private int mN = 0;
  private int mK = -1;
  private BitSet mRow = new BitSet();

  @Override
  public Z next() {
    mK = mRow.nextSetBit(mK + 1);
    if (mK < 0) {
      mRow.set(0, ++mN);
      while (true) {
        final BitSet image = new BitSet(mN);
        for (int k = mRow.nextSetBit(0); k >= 0; k = mRow.nextSetBit(k + 1)) {
          image.set((int) ((long) k * k % mN));
        }
        if (image.equals(mRow)) {
          break;
        }
        mRow = image;
      }
      mK = 0;
    }
    return Z.valueOf(mK);
  }
}
