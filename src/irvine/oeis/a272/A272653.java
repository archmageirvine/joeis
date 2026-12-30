package irvine.oeis.a272;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A272653 Numbers whose binary expansion is an abelian square.
 * @author Gregory Morse
 */
public class A272653 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final int length = Long.SIZE - Long.numberOfLeadingZeros(++mN);
      if ((length & 1) == 0 && 2 * Long.bitCount(mN >>> (length / 2)) == Long.bitCount(mN)) {
        return Z.valueOf(mN);
      }
    }
  }
}
