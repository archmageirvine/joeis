package irvine.oeis.a255;

import java.util.BitSet;

import irvine.math.z.Z;

/**
 * A255316 Distinct terms in triangle A255313, table read by rows.
 * @author Gregory Morse
 */
public class A255316 extends A255313 {

  private BitSet mSums = new BitSet();
  private int mK = -1;

  @Override
  public Z next() {
    if (mK < 0) {
      mSums = distinctSums();
      mK = mSums.nextSetBit(0);
    }
    final int res = mK;
    mK = mSums.nextSetBit(mK + 1);
    return Z.valueOf(res);
  }
}
