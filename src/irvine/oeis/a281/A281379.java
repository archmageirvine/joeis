package irvine.oeis.a281;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A281379 Numbers which are palindromic in their binary reflected Gray code representation.
 * @author Gregory Morse
 */
public class A281379 extends Sequence1 {

  private long mN = -1;

  @Override
  public Z next() {
    while (true) {
      final long gray = ++mN ^ (mN >>> 1);
      if ((Long.reverse(gray) >>> Long.numberOfLeadingZeros(gray)) == gray) {
        return Z.valueOf(mN);
      }
    }
  }
}
