package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A277716 a(n) = A277715(n) / 3.
 * @author Gregory Morse
 */
public class A277716 extends Sequence1 {

  private long mN = -3;

  private long value(final long n) {
    if (n < 2) {
      return n;
    }
    long a = 1;
    long b = 2;
    for (long bit = Long.highestOneBit(n) >>> 1; bit != 0; bit >>>= 1) {
      final long xor = a ^ b;
      if ((n & bit) == 0) {
        a *= 2;
        b = xor;
      } else {
        a = xor;
        b *= 2;
      }
    }
    return a;
  }

  @Override
  public Z next() {
    // The defining recurrence for A264977 preserves residues modulo four.
    do {
      mN += 4;
    } while (value(mN) != 5);
    return Z.valueOf(mN / 3);
  }
}
