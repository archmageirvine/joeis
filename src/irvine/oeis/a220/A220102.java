package irvine.oeis.a220;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A220102 Permutation of natural numbers arising from applying the walk of square spiral (e.g. A214526) to the data of double square spiral (defined in A220098).
 * @author Gregory Morse
 */
public class A220102 extends Sequence1 {

  private long mRing = 1;
  private long mPosition = -2;

  @Override
  public Z next() {
    if (++mPosition == -1) {
      return Z.ONE;
    }
    if (mPosition == 8 * mRing) {
      ++mRing;
      mPosition = 0;
    }
    final long half = 4 * mRing;
    final long start = 2 * mRing - 1;
    return Z.valueOf(start).square().add(1 + 2 * (mPosition % half) + ((mRing + 1 + mPosition / half) & 1));
  }
}
