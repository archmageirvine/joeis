package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A372515 Irregular triangle read by rows where row n lists the positions of zeros in the reversed binary expansion of n.
 * @author Gregory Morse
 */
public class A372515 extends Sequence1 {

  private long mN = 0;
  private long mZeros = 0;

  @Override
  public Z next() {
    while (mZeros == 0) {
      ++mN;
      mZeros = ~mN & (Long.highestOneBit(mN) - 1);
    }
    final int pos = Long.numberOfTrailingZeros(mZeros);
    mZeros &= mZeros - 1;
    return Z.valueOf(pos + 1);
  }
}
