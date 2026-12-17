package irvine.oeis.a175;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A175597 Minimum run length in the binary representation of n.
 * @author Gregory Morse
 */
public class A175597 extends Sequence1 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    final int length = mN.bitLength();
    int min = length;
    int run = 1;
    boolean prev = mN.testBit(0);
    for (int k = 1; k < length; ++k) {
      final boolean bit = mN.testBit(k);
      if (bit == prev) {
        ++run;
      } else {
        min = Math.min(min, run);
        run = 1;
        prev = bit;
      }
    }
    return Z.valueOf(Math.min(min, run));
  }
}
