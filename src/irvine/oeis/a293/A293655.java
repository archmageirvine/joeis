package irvine.oeis.a293;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A293655 Numbers having in binary representation more zeros than their squares.
 * @author Gregory Morse
 */
public class A293655 extends Sequence1 {

  private long mN = 0;

  private int zeros(final long n) {
    return Long.SIZE - Long.numberOfLeadingZeros(n) - Long.bitCount(n);
  }

  @Override
  public Z next() {
    while (true) {
      ++mN;
      if (zeros(mN) > zeros(Math.multiplyExact(mN, mN))) {
        return Z.valueOf(mN);
      }
    }
  }
}
