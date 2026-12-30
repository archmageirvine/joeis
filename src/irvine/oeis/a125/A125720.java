package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A125720 A variation on the Thue-Morse sequence.
 * @author Gregory Morse
 */
public class A125720 extends Sequence1 {

  private long mN = -1;

  @Override
  public Z next() {
    long n = ++mN;
    boolean bit = false;
    while (n > 0) {
      final long half = Long.highestOneBit(n);
      n -= half;
      if (half - n <= Long.numberOfTrailingZeros(half) + 1) {
        bit = !bit;
      }
    }
    return bit ? Z.ONE : Z.ZERO;
  }
}
