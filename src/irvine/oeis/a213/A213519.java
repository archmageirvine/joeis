package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a121.A121571;

/**
 * A213519 Numbers that are the sum of cubes of distinct primes.
 * @author Gregory Morse
 */
public class A213519 extends Sequence1 {

  private final Z mGaps = A121571.gaps(3);
  private Z mK = Z.NEG_ONE;

  @Override
  public Z next() {
    do {
      mK = mK.add(1);
    } while (mK.compareTo(mGaps.bitLength()) < 0 && mGaps.testBit(mK.intValue()));
    return mK;
  }
}
