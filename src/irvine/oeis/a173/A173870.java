package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a114.A114994;

/**
 * A173870 Consider each term k contained in A114994; write 2k if and only if 2k is not a member of A114994.
 * @author Gregory Morse
 */
public class A173870 extends Sequence0 {

  private final A114994 mSeq = new A114994();

  @Override
  public Z next() {
    while (true) {
      final Z k = mSeq.next();
      if (k.bitCount() >= 2) {
        final int zeros = k.getLowestSetBit();
        if (k.shiftRight(zeros + 1).getLowestSetBit() == zeros) {
          return k.multiply2();
        }
      }
    }
  }
}
